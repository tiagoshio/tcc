package br.com.catolica.tcc.services;

import br.com.catolica.tcc.dtos.CreateCurriculumRequestDto;
import br.com.catolica.tcc.dtos.CurriculumResponseDto;

import java.util.UUID;

public interface CurriculumService
{
    UUID createCurriculum(CreateCurriculumRequestDto dto);
    CurriculumResponseDto getCurriculum(UUID id);
}
