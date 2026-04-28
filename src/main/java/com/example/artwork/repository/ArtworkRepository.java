package com.example.artwork.repository;

import com.example.artwork.model.entity.Artwork;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
    @Query("SELECT a FROM Artwork a WHERE LOWER(a.title) LIKE LOWER(CONCAT('%', :k, '%')) OR LOWER(a.artist) LIKE LOWER(CONCAT('%', :k, '%'))")
    Page<Artwork> search(String k, Pageable p);
}