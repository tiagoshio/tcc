package br.com.catolica.curriculum_service.dtos;

import java.util.UUID;

public record CourseResponseDto(UUID id, String name, Integer numHours) {}
