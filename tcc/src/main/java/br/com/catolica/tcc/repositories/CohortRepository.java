package br.com.catolica.tcc.repositories;

import br.com.catolica.tcc.domain.Cohort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CohortRepository extends JpaRepository<Cohort, UUID>
{
    boolean existsByDegreeProgramIdAndEntrySemesterId(UUID degreeProgramId, UUID entrySemesterId);
}
