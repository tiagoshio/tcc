package br.com.catolica.curriculum_service.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateDegreeRequestDto
(
    @NotBlank(message = "Nome não pode ficar em branco.")
    @Size
    (
        min = 7, max = 35,
        message = "Nome deve ter entre 7 e 35 caracteres."
    )
    String name,

    @NotNull(message = "Quantidade de semestres não pode ser nulo.")
    @Min(value = 4, message = "Quantidade mínima de semestres é 4.")
    Integer numSemesters
) {}
