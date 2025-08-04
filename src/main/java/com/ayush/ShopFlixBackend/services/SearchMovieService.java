package com.ayush.ShopFlixBackend.services;

import com.ayush.ShopFlixBackend.entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SearchMovieService {
    Page<Movie> search(String query, Pageable pageable);
}