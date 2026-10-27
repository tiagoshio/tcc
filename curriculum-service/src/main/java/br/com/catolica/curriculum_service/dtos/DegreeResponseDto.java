package br.com.catolica.curriculum_service.dtos;

import java.util.UUID;

public record DegreeResponseDto(UUID id, String name, Integer numSemesters) {}
