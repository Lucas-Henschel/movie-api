package com.furb.webII.movie_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.furb.webII.movie_api.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
    @Query("SELECT m FROM movie m WHERE m.winner = true")
    List<Movie> listaVencedores();
}
