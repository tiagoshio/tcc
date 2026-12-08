package br.com.catolica.tcc.services;

import br.com.catolica.tcc.dtos.CreateDegreeProgramRequestDto;
import br.com.catolica.tcc.dtos.DegreeProgramResponseDto;

import java.util.List;
import java.util.UUID;

public interface DegreeProgramService
{
    UUID create(CreateDegreeProgramRequestDto dto);
    List<DegreeProgramResponseDto> getAll();
    DegreeProgramResponseDto get(UUID id);
}
