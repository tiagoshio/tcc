package br.com.catolica.curriculum_service.services;

import br.com.catolica.curriculum_service.domain.Degree;
import br.com.catolica.curriculum_service.dtos.CreateDegreeRequestDto;
import br.com.catolica.curriculum_service.dtos.DegreeResponseDto;

import java.util.List;
import java.util.UUID;

public interface DegreeService
{
    UUID createDegree(CreateDegreeRequestDto dto);
    List<DegreeResponseDto> getDegrees();
    DegreeResponseDto getDegree(UUID id);
}
