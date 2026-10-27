package br.com.catolica.curriculum_service.dtos;

import java.util.List;
import java.util.UUID;

public record CurriculumResponseDto(
   UUID id,
   String name,
   Integer totalNumHours,
   DegreeResponseDto degree,
   List<CourseResponseDto> courses
) {}
