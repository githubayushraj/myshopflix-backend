package com.ayush.ShopFlixBackend.services;

import com.ayush.ShopFlixBackend.repo.ProductsRepo;
import com.ayush.ShopFlixBackend.entity.Products;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class SearchProductServiceImpl implements SearchProductService {

    @Autowired
    private ProductsRepo productRepository;

    @Override
    public Page<Products> search(String query, Pageable pageable) {
        if (query == null || query.trim().isEmpty()) {
            // Return all products if no search term is provided
            return productRepository.findAll(pageable);
        }

        // Use FULLTEXT search on name, main_category, sub_category
        return productRepository.searchProducts(query, pageable);
    }

    // Fetch paginated products items by main category
    public Page<Products> findByMainCategory(String main_category, int page, int size) {
        return productRepository.findByMainCategory(main_category, PageRequest.of(page, size));
    }
}
