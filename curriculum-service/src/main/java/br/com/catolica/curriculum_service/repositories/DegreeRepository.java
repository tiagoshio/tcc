package br.com.catolica.curriculum_service.repositories;

import br.com.catolica.curriculum_service.domain.Degree;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DegreeRepository extends JpaRepository<Degree, UUID> {}
