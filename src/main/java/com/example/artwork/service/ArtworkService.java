package com.example.artwork.service;

import com.example.artwork.model.dto.ArtworkDTO;
import org.springframework.data.domain.Page;

public interface ArtworkService {
    Page<ArtworkDTO> searchAndPaginate(String keyword, int page);
    ArtworkDTO findById(Long id);
    void save(ArtworkDTO dto);
    void delete(Long id);
    long count();
}