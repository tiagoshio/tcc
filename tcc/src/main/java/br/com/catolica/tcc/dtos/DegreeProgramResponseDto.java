package br.com.catolica.tcc.dtos;

import java.util.UUID;

public record DegreeProgramResponseDto(UUID id, String name, Integer durationInSemesters) {}
