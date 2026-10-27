package br.com.catolica.curriculum_service.services.impl;

import br.com.catolica.curriculum_service.dtos.CreateDegreeRequestDto;
import br.com.catolica.curriculum_service.dtos.DegreeResponseDto;
import br.com.catolica.curriculum_service.exceptions.NotFoundException;
import br.com.catolica.curriculum_service.mappers.DegreeMapper;
import br.com.catolica.curriculum_service.repositories.DegreeRepository;
import br.com.catolica.curriculum_service.services.DegreeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DegreeServiceImpl implements DegreeService
{
    private final DegreeMapper degreeMapper;
    private final DegreeRepository degreeRepository;

    @Override
    public UUID createDegree(CreateDegreeRequestDto dto)
    {
        return degreeRepository.save(degreeMapper.toEntity(dto)).getId();
    }

    @Override
    public List<DegreeResponseDto> getDegrees()
    {
        return degreeRepository.findAll()
            .stream()
            .map(degreeMapper::toDto)
            .toList();
    }

    @Override
    public DegreeResponseDto getDegree(UUID id)
    {
        var degree = degreeRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Curso não foi encontrado."));
        return degreeMapper.toDto(degree);
    }
}
