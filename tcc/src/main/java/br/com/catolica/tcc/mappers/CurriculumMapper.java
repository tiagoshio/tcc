package br.com.catolica.tcc.mappers;

import br.com.catolica.tcc.domain.Course;
import br.com.catolica.tcc.domain.Curriculum;
import br.com.catolica.tcc.dtos.CourseResponseDto;
import br.com.catolica.tcc.dtos.CoursesBySemesterTakenResponseDto;
import br.com.catolica.tcc.dtos.CreateCurriculumRequestDto;
import br.com.catolica.tcc.dtos.CurriculumResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface CurriculumMapper
{
    @Mapping(target = "courses", ignore = true)
    Curriculum toEntity(CreateCurriculumRequestDto dto);

    @Mapping(target = "coursesBySemesterTaken", source = "courses", qualifiedByName = "groupBySemesterTaken")
    @Mapping(target = "electives", source = "courses", qualifiedByName = "getElectives")
    CurriculumResponseDto toDto(Curriculum curriculum);

    CourseResponseDto toCourseDto(Course course);

    @Named("groupBySemesterTaken")
    default List<CoursesBySemesterTakenResponseDto> groupBySemesterTaken(Set<Course> courses)
    {
        var coursesBySemesterTaken = courses.stream()
            .filter(c -> c.getSemesterTaken() != null)
            .collect
            (
                Collectors.groupingBy
                (
                    Course::getSemesterTaken,
                    TreeMap::new,
                    Collectors.mapping(this::toCourseDto, Collectors.toList())
                )
            );

        return coursesBySemesterTaken
            .entrySet()
            .stream()
            .map(e -> new CoursesBySemesterTakenResponseDto(e.getKey(), e.getValue()))
            .toList();
    }

    @Named("getElectives")
    default List<CourseResponseDto> getElectives(Set<Course> courses)
    {
        return courses
            .stream()
            .filter(c -> c.getSemesterTaken() == null)
            .map(this::toCourseDto)
            .toList();
    }
}
