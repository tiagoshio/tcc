package br.com.catolica.curriculum_service.mappers;

import br.com.catolica.curriculum_service.domain.Curriculum;
import br.com.catolica.curriculum_service.dtos.CreateCurriculumRequestDto;
import br.com.catolica.curriculum_service.dtos.CurriculumResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CurriculumMapper
{
    @Mapping(target = "courses", ignore = true)
    Curriculum toEntity(CreateCurriculumRequestDto dto);

    CurriculumResponseDto toDto(Curriculum curriculum);
}
