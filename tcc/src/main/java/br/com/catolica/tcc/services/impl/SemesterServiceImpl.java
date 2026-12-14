package br.com.catolica.tcc.services.impl;

import br.com.catolica.tcc.domain.Semester;
import br.com.catolica.tcc.exceptions.NotFoundException;
import br.com.catolica.tcc.repositories.SemesterRepository;
import br.com.catolica.tcc.services.SemesterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SemesterServiceImpl implements SemesterService
{
    private final SemesterRepository semesterRepository;

    @Override
    public void createSubsequentSemesters(Semester entrySemester, Integer durationInSemesters)
    {
        var year = entrySemester.getYear();
        var semester = entrySemester.getSemester();

        for(int i = 1; i < durationInSemesters; i++)
        {
            if(semester == 2)
            {
                year++;
                semester = 1;
            }
            else
            {
                semester = 2;
            }

            if(!this.semesterRepository.existsByYearAndSemester(year, semester))
            {
                var newSemester = new Semester();
                newSemester.setLabel("%d.%d".formatted(year, semester));
                newSemester.setYear(year);
                newSemester.setSemester(semester);

                this.semesterRepository.save(newSemester);
            }
        }
    }
}
