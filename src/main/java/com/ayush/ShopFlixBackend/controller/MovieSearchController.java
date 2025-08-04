package com.ayush.ShopFlixBackend.controller;

import com.ayush.ShopFlixBackend.entity.Movie;
import com.ayush.ShopFlixBackend.exception.ResourceNotFoundException;
import com.ayush.ShopFlixBackend.services.SearchMovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/movies")
public class MovieSearchController {

    @Autowired
    private SearchMovieService searchMovieService;

    @GetMapping("/search")
    public Page<Movie> search(
            @RequestParam(name = "query", required = false) String query,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "20") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Movie> resultPage = searchMovieService.search(query, pageable);

        // If no matching movies found, throw your 404 exception
        if (resultPage == null || resultPage.isEmpty()) {
            throw new ResourceNotFoundException(
                    String.format("No movies found for query: \"%s\"", query == null ? "" : query)
            );
        }

        return resultPage;
    }
}
