package br.com.catolica.curriculum_service.repositories;

import br.com.catolica.curriculum_service.domain.Curriculum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CurriculumRepository extends JpaRepository<Curriculum, UUID> {}
