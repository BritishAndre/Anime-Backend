package com.andre.anime.service.model;

import jakarta.validation.constraints.NotNull;

public record FavoriteRequest(
        @NotNull Boolean favorite
) { }
