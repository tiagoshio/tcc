package br.com.catolica.tcc.services.impl;

import br.com.catolica.tcc.domain.Course;
import br.com.catolica.tcc.domain.Curriculum;
import br.com.catolica.tcc.dtos.CreateCurriculumRequestDto;
import br.com.catolica.tcc.dtos.CurriculumResponseDto;
import br.com.catolica.tcc.exceptions.ConflictCurriculumTotalNumHoursException;
import br.com.catolica.tcc.exceptions.NotFoundException;
import br.com.catolica.tcc.mappers.CourseMapper;
import br.com.catolica.tcc.mappers.CurriculumMapper;
import br.com.catolica.tcc.repositories.CourseRepository;
import br.com.catolica.tcc.repositories.CurriculumRepository;
import br.com.catolica.tcc.repositories.DegreeProgramRepository;
import br.com.catolica.tcc.services.CurriculumService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class CurriculumServiceImpl implements CurriculumService
{
    private final DegreeProgramRepository degreeProgramRepository;
    private final CurriculumRepository curriculumRepository;
    private final CurriculumMapper curriculumMapper;
    private final CourseMapper courseMapper;

    private boolean hoursMatchTotal(List<Course> courses, Integer totalNumHours)
    {
        int sum = courses.stream().mapToInt(Course::getNumHours).sum();
        return sum == totalNumHours;
    }

    @Transactional
    @Override
    public UUID createCurriculum(CreateCurriculumRequestDto dto)
    {
        var degree = this.degreeProgramRepository.findById(dto.degreeId())
            .orElseThrow(() -> new NotFoundException("Curso não foi encontrado."));

        var courses = dto.courses()
            .stream()
            .map(courseMapper::toEntity)
            .toList();

        if(!this.hoursMatchTotal(courses, dto.totalNumHours()))
        {
            throw new ConflictCurriculumTotalNumHoursException
                ("A soma da horas das disciplinas não corresponde com a carga horária total da grade.");
        }

        var curriculum = new Curriculum();
        curriculum.setName(dto.name());
        curriculum.setTotalNumHours(dto.totalNumHours());
        curriculum.setDegree(degree);
        curriculum.setCourses(new HashSet<>(courses));

        return curriculumRepository.save(curriculum).getId();
    }

    @Override
    public CurriculumResponseDto getCurriculum(UUID id)
    {
        var curriculum = this.curriculumRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Currículo não foi encontrado."));

        return this.curriculumMapper.toDto(curriculum);
    }
}
