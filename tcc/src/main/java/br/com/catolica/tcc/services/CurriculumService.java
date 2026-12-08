package br.com.catolica.tcc.services;

import br.com.catolica.tcc.dtos.CreateCurriculumRequestDto;
import br.com.catolica.tcc.dtos.CurriculumResponseDto;

import java.util.UUID;

public interface CurriculumService
{
    UUID create(CreateCurriculumRequestDto dto);
    CurriculumResponseDto get(UUID id);
}
