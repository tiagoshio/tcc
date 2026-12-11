package br.com.catolica.tcc.services;

import br.com.catolica.tcc.domain.Semester;

import java.util.Optional;
import java.util.UUID;

public interface SemesterService
{
    void createSubsequentSemesters(Semester entrySemester, Integer numSemesters);
}
