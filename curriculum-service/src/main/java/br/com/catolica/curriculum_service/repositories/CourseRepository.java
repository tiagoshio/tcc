package br.com.catolica.curriculum_service.repositories;

import br.com.catolica.curriculum_service.domain.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CourseRepository extends JpaRepository<Course, UUID> {}
