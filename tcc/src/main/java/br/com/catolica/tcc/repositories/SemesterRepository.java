package br.com.catolica.tcc.repositories;

import br.com.catolica.tcc.domain.Semester;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SemesterRepository extends JpaRepository<Semester, UUID>
{
    boolean existsByYearAndSemester(Integer year, Integer semester);
}
