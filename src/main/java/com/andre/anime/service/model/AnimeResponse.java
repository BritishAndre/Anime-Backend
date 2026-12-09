package com.andre.anime.service.model;

import com.andre.anime.data.entity.Status;
import java.time.LocalDateTime;

public record AnimeResponse(
        Long id,
        String title,
        String genere,
        Status status,
        Integer watchedEpisodes,
        Integer totalEpisodes,
        Integer rating,
        String note,
        LocalDateTime addedAt,
        boolean favorite
) { }
