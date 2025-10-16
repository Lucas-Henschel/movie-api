package com.furb.webII.movie_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.furb.webII.movie_api.repository.MovieRepository;

import jakarta.annotation.PostConstruct;

@Service
public class MovieService {

    @Value("${csv.file.path}")
    private String filePath;

    @Autowired
    private MovieRepository movieRepository;

    @PostConstruct
    public void loadMovies() {
        System.out.println("aa");
    }

    public String getProdutor() {
        return  movieRepository.findAll().toString();
    }
}
