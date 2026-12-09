package com.andre.anime.service.model;

import jakarta.validation.constraints.NotNull;

// DTO piccolo, solo per il cuore: il body della PATCH è { "favorite": true } oppure { "favorite": false }.
// Boolean (con la B maiuscola) + @NotNull: se il campo manca nel JSON, @Valid risponde 400
// invece di considerarlo "false" in silenzio.
public record FavoriteRequest(
        @NotNull Boolean favorite
) { }
