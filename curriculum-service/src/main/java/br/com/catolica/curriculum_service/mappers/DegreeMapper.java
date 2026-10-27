package br.com.catolica.curriculum_service.mappers;

import br.com.catolica.curriculum_service.domain.Degree;
import br.com.catolica.curriculum_service.dtos.CreateDegreeRequestDto;
import br.com.catolica.curriculum_service.dtos.DegreeResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DegreeMapper
{
    Degree toEntity(CreateDegreeRequestDto dto);

    DegreeResponseDto toDto(Degree entity);
}
