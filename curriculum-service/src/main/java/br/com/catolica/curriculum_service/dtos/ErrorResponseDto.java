package br.com.catolica.curriculum_service.dtos;

import java.util.List;

public record ErrorResponseDto
(
    Integer status,
    String message,
    List<FieldErrorDto> fieldErrors
) {}
