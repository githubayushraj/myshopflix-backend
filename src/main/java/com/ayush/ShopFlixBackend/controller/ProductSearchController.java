package com.ayush.ShopFlixBackend.controller;

import com.ayush.ShopFlixBackend.entity.Products;
import com.ayush.ShopFlixBackend.exception.ResourceNotFoundException;
import com.ayush.ShopFlixBackend.services.SearchProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductSearchController {

    @Autowired
    private SearchProductService searchService;

    @GetMapping("/search")
    public Page<Products> search(
            @RequestParam(name = "query", required = false) String query,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Products> resultPage = searchService.search(query, pageable);

        if (resultPage == null || resultPage.isEmpty()) {
            String q = (query == null ? "" : query);
            throw new ResourceNotFoundException(
                    String.format("No products found for query: \"%s\"", q)
            );
        }

        return resultPage;
    }

}
