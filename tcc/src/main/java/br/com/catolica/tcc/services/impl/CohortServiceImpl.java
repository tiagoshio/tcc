package br.com.catolica.tcc.services.impl;

import br.com.catolica.tcc.domain.Cohort;
import br.com.catolica.tcc.dtos.CreateCohortRequestDto;
import br.com.catolica.tcc.exceptions.NotFoundException;
import br.com.catolica.tcc.exceptions.OnlyCohortPerDegreeProgramAndEntrySemester;
import br.com.catolica.tcc.repositories.CohortRepository;
import br.com.catolica.tcc.repositories.CurriculumRepository;
import br.com.catolica.tcc.repositories.DegreeProgramRepository;
import br.com.catolica.tcc.repositories.SemesterRepository;
import br.com.catolica.tcc.services.CohortService;
import br.com.catolica.tcc.services.SemesterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CohortServiceImpl implements CohortService
{
    private final SemesterService semesterService;
    private final SemesterRepository semesterRepository;
    private final CohortRepository cohortRepository;
    private final DegreeProgramRepository degreeProgramRepository;
    private final CurriculumRepository curriculumRepository;

    //todo: tenho que garantir que pelo menos um semestre já esteja cadastrado no banco de dados
    @Override
    public UUID create(CreateCohortRequestDto dto)
    {
        var entrySemester = this.semesterRepository.findById(dto.entrySemesterId())
            .orElseThrow(() -> new NotFoundException("Semestre de ingresso não foi encontrado."));

        var degreeProgram = this.degreeProgramRepository.findById(dto.degreeProgramId())
            .orElseThrow(() -> new NotFoundException("Curso não foi encontrado."));

        if(this.cohortRepository.existsByDegreeProgramIdAndEntrySemesterId(degreeProgram.getId(), entrySemester.getId()))
        {
            throw new OnlyCohortPerDegreeProgramAndEntrySemester("Só deve existir uma turma com o semestre de ingresso por curso.");
        }

        var curriculum = this.curriculumRepository.findById(dto.curriculumId())
            .orElseThrow(() -> new NotFoundException("Currículo não foi encontrado."));

        this.semesterService.createSubsequentSemesters(entrySemester, degreeProgram.getDurationInSemesters());

        var cohort = new Cohort();
        cohort.setName("Turma %d.%d".formatted(entrySemester.getYear(), entrySemester.getSemester()));
        cohort.setDegreeProgram(degreeProgram);
        cohort.setCurriculum(curriculum);
        cohort.setEntrySemester(entrySemester);

        return this.cohortRepository.save(cohort).getId();
    }
}
