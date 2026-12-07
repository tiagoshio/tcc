package br.com.catolica.tcc.mappers;

import br.com.catolica.tcc.domain.Curriculum;
import br.com.catolica.tcc.dtos.CreateCurriculumRequestDto;
import br.com.catolica.tcc.dtos.CurriculumResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CurriculumMapper
{
    @Mapping(target = "courses", ignore = true)
    Curriculum toEntity(CreateCurriculumRequestDto dto);

    CurriculumResponseDto toDto(Curriculum curriculum);
}
