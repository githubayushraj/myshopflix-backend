package com.ayush.ShopFlixBackend.repo;

import com.ayush.ShopFlixBackend.entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepo extends JpaRepository<Movie, Long> {

    @Query(value = """
        SELECT * FROM movies
        WHERE MATCH(series_title, overview, genre, director)
        AGAINST (:query IN NATURAL LANGUAGE MODE)
        """,
            countQuery = """
        SELECT COUNT(*) FROM movies
        WHERE MATCH(series_title, overview, genre, director)
        AGAINST (:query IN NATURAL LANGUAGE MODE)
        """,
            nativeQuery = true)
    Page<Movie> searchMovies(@Param("query") String query, Pageable pageable);
}
