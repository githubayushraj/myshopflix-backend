package com.ayush.ShopFlixBackend.controller;

import com.ayush.ShopFlixBackend.entity.Movie;
import com.ayush.ShopFlixBackend.entity.Products;
import com.ayush.ShopFlixBackend.services.ProductsServices;
import com.ayush.ShopFlixBackend.services.SearchMovieService;
import com.ayush.ShopFlixBackend.services.SearchMovieServiceImpl;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/shopflix")
@CrossOrigin(
        origins = {
                "http://localhost:5173",
                "https://myshopflix.in",
                "https://www.myshopflix.in"
        },
        allowCredentials = "true"
)
public class ShopflixController {

    private final SearchMovieServiceImpl movieServices;
    private final ProductsServices productsServices;

    public ShopflixController(SearchMovieServiceImpl movieServices, ProductsServices productsServices) {
        this.movieServices = movieServices;
        this.productsServices = productsServices;
    }

    @GetMapping("/movies")
    public Page<Movie> getMovies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "21") int size
    ) {
        return movieServices.getMovies(PageRequest.of(page, size));
    }

    @GetMapping("/category")
    public Page<Products> getDataByMainCategory(
            @RequestParam("main_category") String mainCategory,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return productsServices.findByMainCategory(mainCategory, page, size);
    }
}