package br.com.catolica.tcc.repositories;

import br.com.catolica.tcc.domain.DegreeProgram;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DegreeProgramRepository extends JpaRepository<DegreeProgram, UUID> {}
