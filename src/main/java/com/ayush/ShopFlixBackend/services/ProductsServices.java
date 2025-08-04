package com.ayush.ShopFlixBackend.services;

import com.ayush.ShopFlixBackend.repo.ProductsRepo;
import com.ayush.ShopFlixBackend.repo.UserItemRepo;
import com.ayush.ShopFlixBackend.dto.ProductDTO;
import com.ayush.ShopFlixBackend.entity.Products;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class ProductsServices {

    private final ProductsRepo repo;


    public ProductsServices(ProductsRepo repo, UserItemRepo userItemRepo) {
        this.repo = repo;
    }

    // Fetch paginated KitchenStorage items by main category
    public Page<Products> findByMainCategory(String main_category, int page, int size) {
        return repo.findByMainCategory(main_category, PageRequest.of(page, size));
    }


    // ✅ Return ProductDTO instead of Products entity
// ✅ Return ProductDTO instead of Products entity
    public ProductDTO getProductDtoById(Long id) {
        Products product = repo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with ID: " + id));

        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getImage(), // Assuming your entity has a field `image`
                "/products/" + product.getId() // Adjust this link if needed
        );
    }







}
