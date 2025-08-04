package com.ayush.ShopFlixBackend.services;

import com.ayush.ShopFlixBackend.repo.MovieRepo;
import com.ayush.ShopFlixBackend.entity.Movie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchMovieServiceImpl implements SearchMovieService {

    @Autowired
    private MovieRepo movieRepository;

    @Override
    public Page<Movie> search(String query, Pageable pageable) {
        if (query == null || query.trim().isEmpty()) {
            return movieRepository.findAll(pageable);
        }
        return movieRepository.searchMovies(query, pageable);
    }

    public List<Movie> getMoviebyId(List<Long> ids){
        return movieRepository.findAllById(ids);
    }

    public Page<Movie> getMovies(Pageable Pageable){
        return movieRepository.findAll(Pageable);
    }
}
