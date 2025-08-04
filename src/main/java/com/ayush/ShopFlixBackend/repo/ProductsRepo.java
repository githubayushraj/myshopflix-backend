package com.ayush.ShopFlixBackend.repo;

import com.ayush.ShopFlixBackend.entity.Products;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductsRepo extends JpaRepository<Products, Long> {

    @Query(value = """
        SELECT * FROM products
        WHERE MATCH(name, main_category, sub_category)
        AGAINST (:query IN NATURAL LANGUAGE MODE)
        """,
            countQuery = """
        SELECT COUNT(*) FROM products
        WHERE MATCH(name, main_category, sub_category)
        AGAINST (:query IN NATURAL LANGUAGE MODE)
        """,
            nativeQuery = true)
    Page<Products> searchProducts(@Param("query") String query, Pageable pageable);

    Page<Products> findByMainCategory(String mainCategory, Pageable pageable);
}
