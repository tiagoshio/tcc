package br.com.catolica.tcc.services;

import br.com.catolica.tcc.dtos.CreateCohortRequestDto;

import java.util.UUID;

public interface CohortService
{
    UUID create(CreateCohortRequestDto dto);
}
