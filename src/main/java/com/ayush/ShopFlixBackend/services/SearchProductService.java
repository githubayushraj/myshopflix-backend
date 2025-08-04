package com.ayush.ShopFlixBackend.services;

import com.ayush.ShopFlixBackend.entity.Products;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SearchProductService {
    Page<Products> search(String query, Pageable pageable);
}