package com.example.artwork.model.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class ArtworkDTO {
    private Long id;

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 5, max = 150, message = "Tiêu đề từ 5-150 ký tự")
    private String title;

    @NotBlank(message = "Tên họa sĩ không được để trống")
    @Pattern(regexp = "^\\S+$", message = "Tên họa sĩ không được chứa khoảng trắng")
    private String artist;

    @NotNull(message = "Ngày ra mắt không được để trống")
    @PastOrPresent(message = "Ngày ra mắt không được ở tương lai")
    private LocalDate date;
}