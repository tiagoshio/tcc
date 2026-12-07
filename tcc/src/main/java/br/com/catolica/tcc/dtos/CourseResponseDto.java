package br.com.catolica.tcc.dtos;

import java.util.UUID;

public record CourseResponseDto(UUID id, String name, Integer numHours) {}
