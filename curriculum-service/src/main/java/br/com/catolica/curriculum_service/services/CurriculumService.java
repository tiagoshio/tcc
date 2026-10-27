package br.com.catolica.curriculum_service.services;

import br.com.catolica.curriculum_service.dtos.CreateCurriculumRequestDto;
import br.com.catolica.curriculum_service.dtos.CurriculumResponseDto;

import java.util.UUID;

public interface CurriculumService
{
    UUID createCurriculum(CreateCurriculumRequestDto dto);
    CurriculumResponseDto getCurriculum(UUID id);
}
