package br.com.catolica.tcc.mappers;

import br.com.catolica.tcc.domain.Course;
import br.com.catolica.tcc.dtos.CourseResponseDto;
import br.com.catolica.tcc.dtos.CreateCourseRequestDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseMapper
{
    Course toEntity(CreateCourseRequestDto dto);
    CourseResponseDto toDto(Course entity);
}
