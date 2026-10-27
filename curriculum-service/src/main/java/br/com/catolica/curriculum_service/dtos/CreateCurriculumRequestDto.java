package br.com.catolica.curriculum_service.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;
import java.util.UUID;

public record CreateCurriculumRequestDto
(
    @NotBlank(message = "Nome não pode ficar em branco.")
    @Size
    (
        min = 5, max = 25,
        message = "Nome deve ter entre 5 e 25 caracteres."
    )
    String name,

    @NotNull(message = "Carga horária total não pode ser nula.")
    @Min(value = 1, message = "Carga horária total deve ser maior que zero.")
    Integer totalNumHours,

    @NotNull(message = "ID do curso não pode ser nulo.")
    UUID degreeId,

    @NotNull(message = "Lista de disciplinas não pode ser nula.")
    List<@NotNull(message = "ID de uma disciplina não pode ser nula.") UUID> courses,

    @NotNull(message = "Lista de novas disciplinas não pode ser nula.")
    List<@Valid CreateCourseRequestDto> newCourses
) {}