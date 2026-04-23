package com.weg.net.musicaplaylist.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public record MusicaRequestDTO (
        @NotBlank String nome,
        @NotBlank String artista
){
}
