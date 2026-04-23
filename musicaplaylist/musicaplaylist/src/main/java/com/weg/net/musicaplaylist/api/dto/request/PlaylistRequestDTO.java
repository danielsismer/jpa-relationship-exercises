package com.weg.net.musicaplaylist.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public record PlaylistRequestDTO(
        @NotBlank String nome
){
}
