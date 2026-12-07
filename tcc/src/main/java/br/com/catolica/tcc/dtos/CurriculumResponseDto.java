package br.com.catolica.tcc.dtos;

import java.util.List;
import java.util.UUID;

public record CurriculumResponseDto(
   UUID id,
   String name,
   Integer totalNumHours,
   DegreeProgramResponseDto degree,
   List<CourseResponseDto> courses
) {}
