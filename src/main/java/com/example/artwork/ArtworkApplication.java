package com.example.artwork;

import com.example.artwork.model.dto.ArtworkDTO;
import com.example.artwork.service.ArtworkService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class ArtworkApplication {

    public static void main(String[] args) {
        SpringApplication.run(ArtworkApplication.class, args);
    }

    @Bean
    public CommandLineRunner seedData(ArtworkService artworkService) {
        return args -> {
            artworkService.save(new ArtworkDTO(null, "Mona Lisa", "DaVinci", LocalDate.of(1503, 10, 10)));
            artworkService.save(new ArtworkDTO(null, "The Starry Night", "VanGogh", LocalDate.of(1889, 6, 1)));
            artworkService.save(new ArtworkDTO(null, "The Scream", "EdvardMunch", LocalDate.of(1893, 1, 1)));
            artworkService.save(new ArtworkDTO(null, "Guernica", "PabloPicasso", LocalDate.of(1937, 4, 26)));
            artworkService.save(new ArtworkDTO(null, "The Kiss", "GustavKlimt", LocalDate.of(1908, 1, 1)));
            artworkService.save(new ArtworkDTO(null, "Girl with a Pearl", "Vermeer", LocalDate.of(1665, 1, 1)));
            artworkService.save(new ArtworkDTO(null, "Birth of Venus", "Botticelli", LocalDate.of(1486, 1, 1)));
            artworkService.save(new ArtworkDTO(null, "The Last Supper", "DaVinci", LocalDate.of(1498, 2, 9)));
            artworkService.save(new ArtworkDTO(null, "Bức tranh mùa thu", "NguyenTienThanh", LocalDate.of(2023, 10, 15)));
            artworkService.save(new ArtworkDTO(null, "Water Lilies", "ClaudeMonet", LocalDate.of(1919, 1, 1)));
        };
    }
}