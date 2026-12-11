package br.com.catolica.tcc.dtos;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateCohortRequestDto
(
    @NotNull(message = "Curso não pode ser nulo.")
    UUID degreeProgramId,

    @NotNull(message = "Grade curricular não pode ser nula.")
    UUID curriculumId,

    @NotNull(message = "Semestre de ingresso não pode ser nulo.")
    UUID entrySemesterId
) {}
