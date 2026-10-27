package br.com.catolica.curriculum_service.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateCourseRequestDto
(
    @NotBlank(message = "Nome não pode ficar em branco.")
    @Size
    (
        min = 5, max = 35,
        message = "Nome deve ter entre 5 e 35 caracteres."
    )
    String name,

    @NotNull(message = "Quantidade de horas não pode ser nula.")
    @Min(value = 1, message = "Quantidade de horas deve ser maior que zero.")
    Integer numHours
) {}
