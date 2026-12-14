package br.com.catolica.tcc.dtos;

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

    @NotNull(message = "Carga horária não pode ser nula.")
    @Min(value = 1, message = "Carga horária deve ser maior que zero.")
    Integer workload,

    @Min(value = 1, message = "Semestre que é cursada deve ser maior que zero.")
    Integer semesterTaken
) {}
