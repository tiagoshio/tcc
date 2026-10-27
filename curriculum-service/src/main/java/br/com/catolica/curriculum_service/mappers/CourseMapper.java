package br.com.catolica.curriculum_service.mappers;

import br.com.catolica.curriculum_service.domain.Course;
import br.com.catolica.curriculum_service.dtos.CourseResponseDto;
import br.com.catolica.curriculum_service.dtos.CreateCourseRequestDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseMapper
{
    Course toEntity(CreateCourseRequestDto dto);
    CourseResponseDto toDto(Course entity);
}
