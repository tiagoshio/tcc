package br.com.catolica.curriculum_service.services.impl;

import br.com.catolica.curriculum_service.domain.Course;
import br.com.catolica.curriculum_service.domain.Curriculum;
import br.com.catolica.curriculum_service.dtos.CreateCurriculumRequestDto;
import br.com.catolica.curriculum_service.dtos.CurriculumResponseDto;
import br.com.catolica.curriculum_service.exceptions.ConflictCurriculumTotalNumHoursException;
import br.com.catolica.curriculum_service.exceptions.CurriculumWithoutCourses;
import br.com.catolica.curriculum_service.exceptions.NotFoundException;
import br.com.catolica.curriculum_service.mappers.CourseMapper;
import br.com.catolica.curriculum_service.mappers.CurriculumMapper;
import br.com.catolica.curriculum_service.repositories.CourseRepository;
import br.com.catolica.curriculum_service.repositories.CurriculumRepository;
import br.com.catolica.curriculum_service.repositories.DegreeRepository;
import br.com.catolica.curriculum_service.services.CurriculumService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class CurriculumServiceImpl implements CurriculumService
{
    private final DegreeRepository degreeRepository;
    private final CurriculumRepository curriculumRepository;
    private final CurriculumMapper curriculumMapper;
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    private boolean hoursMatchTotal(Collection<Course> courses, Integer totalNumHours)
    {
        int sum = courses.stream().mapToInt(Course::getNumHours).sum();
        return sum == totalNumHours;
    }

    @Transactional
    @Override
    public UUID createCurriculum(CreateCurriculumRequestDto dto)
    {
        var degree = this.degreeRepository.findById(dto.degreeId())
            .orElseThrow(() -> new NotFoundException("Curso não foi encontrado."));

        if(dto.newCourses().isEmpty() && dto.courses().isEmpty())
        {
            throw new CurriculumWithoutCourses("Não é possível criar uma grade sem disciplinas.");
        }

        var existingCourses = this.courseRepository.findAllById(dto.courses());

        if(existingCourses.size() != dto.courses().size())
        {
            throw new NotFoundException("Uma ou mais disciplinas não foram encontradas.");
        }

        var newCourses = dto.newCourses()
            .stream()
            .map(courseMapper::toEntity)
            .toList();

        var allCourses = new ArrayList<>(newCourses);
        allCourses.addAll(existingCourses);

        if(!this.hoursMatchTotal(allCourses, dto.totalNumHours()))
        {
            throw new ConflictCurriculumTotalNumHoursException
                ("A soma da horas das disciplinas não corresponde com a carga horária total da grade.");
        }

        var curriculum = new Curriculum();
        curriculum.setName(dto.name());
        curriculum.setTotalNumHours(dto.totalNumHours());
        curriculum.setDegree(degree);
        curriculum.setCourses(new HashSet<>(allCourses));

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
