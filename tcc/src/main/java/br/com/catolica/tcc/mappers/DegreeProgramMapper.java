package br.com.catolica.tcc.mappers;

import br.com.catolica.tcc.domain.DegreeProgram;
import br.com.catolica.tcc.dtos.CreateDegreeProgramRequestDto;
import br.com.catolica.tcc.dtos.DegreeProgramResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DegreeProgramMapper
{
    DegreeProgram toEntity(CreateDegreeProgramRequestDto dto);

    DegreeProgramResponseDto toDto(DegreeProgram entity);
}
