package br.com.catolica.tcc.repositories;

import br.com.catolica.tcc.domain.Curriculum;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CurriculumRepository extends JpaRepository<Curriculum, UUID> {}
