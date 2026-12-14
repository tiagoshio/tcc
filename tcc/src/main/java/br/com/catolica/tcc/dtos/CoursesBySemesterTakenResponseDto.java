package br.com.catolica.tcc.dtos;

import java.util.List;

public record CoursesBySemesterTakenResponseDto
(
    Integer number,
    List<CourseResponseDto> courses
) {}
