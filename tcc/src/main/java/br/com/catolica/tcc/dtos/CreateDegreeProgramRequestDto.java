package br.com.catolica.tcc.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateDegreeProgramRequestDto
(
    @NotBlank(message = "Nome não pode ficar em branco.")
    @Size
    (
        min = 7, max = 35,
        message = "Nome deve ter entre 7 e 35 caracteres."
    )
    String name,

    @NotNull(message = "Duração em semestres não pode ser nula.")
    @Min(value = 4, message = "Duração em semestres mínima é 4.")
    Integer durationInSemesters
) {}
