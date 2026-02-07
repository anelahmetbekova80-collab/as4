package com.example.as4.service;




import com.example.as4.model.dto.MovieDTO;

import java.util.List;

public interface MovieService {
    MovieDTO create(MovieDTO dto);
    MovieDTO getById(Long id);
    List<MovieDTO> getAll();
    MovieDTO update(Long id, MovieDTO dto);
    void delete(Long id);
}









