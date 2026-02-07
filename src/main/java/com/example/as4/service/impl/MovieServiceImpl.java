package com.example.as4.service.impl;

import com.example.as4.model.dto.MovieDTO;
import com.example.as4.model.entity.Movie;
import com.example.as4.repository.MovieRepository;
import com.example.as4.service.MovieService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;

    public MovieServiceImpl(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Override
    public MovieDTO create(MovieDTO dto) {
        Movie movie = Movie.builder()
                .title(dto.getTitle())
                .genre(dto.getGenre())
                .duration(dto.getDuration())
                .rating(dto.getRating())
                .build();

        movie = movieRepository.save(movie);
        return mapToDTO(movie);
    }

    @Override
    public MovieDTO getById(Long id) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        return mapToDTO(movie);
    }

    @Override
    public List<MovieDTO> getAll() {
        return movieRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public MovieDTO update(Long id, MovieDTO dto) {
        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        movie.setTitle(dto.getTitle());
        movie.setGenre(dto.getGenre());
        movie.setDuration(dto.getDuration());
        movie.setRating(dto.getRating());

        movie = movieRepository.save(movie);
        return mapToDTO(movie);
    }

    @Override
    public void delete(Long id) {
        movieRepository.deleteById(id);
    }

    private MovieDTO mapToDTO(Movie movie) {
        return MovieDTO.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .genre(movie.getGenre())
                .duration(movie.getDuration())
                .rating(movie.getRating())
                .build();
    }
}
















