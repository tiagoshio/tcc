package br.com.catolica.tcc.dtos;

import java.util.List;

public record ErrorResponseDto
(
    Integer status,
    String message,
    List<FieldErrorDto> fieldErrors
) {}
