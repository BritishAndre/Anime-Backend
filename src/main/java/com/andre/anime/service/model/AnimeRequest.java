package com.andre.anime.service.model;

import com.andre.anime.data.entity.Status;
import jakarta.validation.constraints.*;

public record AnimeRequest(
        @NotBlank
        @Size(max=255)
        String title,

        @Size(max=100)
        String genere,

        @NotNull
        Status status,

        @NotNull
        @Min(0)
        Integer watchedEpisodes,

        @NotNull
        @Min(0)
        Integer totalEpisodes,

        @Min(1)
        @Max(10)
        Integer rating,

        @Size(max=255)
        String note
) { }