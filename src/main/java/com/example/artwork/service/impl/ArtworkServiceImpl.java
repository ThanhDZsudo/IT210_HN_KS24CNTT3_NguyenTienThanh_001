package com.example.artwork.service.impl;

import com.example.artwork.model.dto.ArtworkDTO;
import com.example.artwork.model.entity.Artwork;
import com.example.artwork.repository.ArtworkRepository;
import com.example.artwork.service.ArtworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ArtworkServiceImpl implements ArtworkService {
    private final ArtworkRepository repo;

    private ArtworkDTO toDTO(Artwork e) {
        return ArtworkDTO.builder().id(e.getId()).title(e.getTitle()).artist(e.getArtist()).date(e.getDate()).build();
    }

    private Artwork toEntity(ArtworkDTO d) {
        return Artwork.builder().id(d.getId()).title(d.getTitle()).artist(d.getArtist()).date(d.getDate()).build();
    }

    @Override
    public Page<ArtworkDTO> searchAndPaginate(String keyword, int page) {
        Pageable p = PageRequest.of(page, 5, Sort.by("id").descending());
        return repo.search(keyword, p).map(this::toDTO);
    }

    @Override
    public ArtworkDTO findById(Long id) {
        return repo.findById(id).map(this::toDTO).orElse(new ArtworkDTO());
    }

    @Override
    public void save(ArtworkDTO dto) { repo.save(toEntity(dto)); }

    @Override
    public void delete(Long id) { repo.deleteById(id); }

    @Override
    public long count() { return repo.count(); }
}