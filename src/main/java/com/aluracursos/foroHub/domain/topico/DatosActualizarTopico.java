package com.aluracursos.foroHub.domain.topico;

import jakarta.validation.constraints.NotBlank;

public record DatosActualizarTopico(
        String titulo,
        String mensaje,
        String autor,
        String curso
) {
}
