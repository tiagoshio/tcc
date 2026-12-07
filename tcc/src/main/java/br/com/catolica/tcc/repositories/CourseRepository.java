package br.com.catolica.tcc.repositories;

import br.com.catolica.tcc.domain.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CourseRepository extends JpaRepository<Course, UUID> {}
