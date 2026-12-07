package br.com.catolica.tcc.services.impl;

import br.com.catolica.tcc.dtos.CreateDegreeProgramRequestDto;
import br.com.catolica.tcc.dtos.DegreeProgramResponseDto;
import br.com.catolica.tcc.exceptions.NotFoundException;
import br.com.catolica.tcc.mappers.DegreeProgramMapper;
import br.com.catolica.tcc.repositories.DegreeProgramRepository;
import br.com.catolica.tcc.services.DegreeProgramService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DegreeProgramServiceImpl implements DegreeProgramService
{
    private final DegreeProgramMapper degreeProgramMapper;
    private final DegreeProgramRepository degreeProgramRepository;

    @Override
    public UUID createDegree(CreateDegreeProgramRequestDto dto)
    {
        return degreeProgramRepository.save(degreeProgramMapper.toEntity(dto)).getId();
    }

    @Override
    public List<DegreeProgramResponseDto> getDegrees()
    {
        return degreeProgramRepository.findAll()
            .stream()
            .map(degreeProgramMapper::toDto)
            .toList();
    }

    @Override
    public DegreeProgramResponseDto getDegree(UUID id)
    {
        var degree = degreeProgramRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Curso não foi encontrado."));
        return degreeProgramMapper.toDto(degree);
    }
}
