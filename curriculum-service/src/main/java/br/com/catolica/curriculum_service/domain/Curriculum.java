package br.com.catolica.curriculum_service.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
@Entity
@Table(name = "curriculums")
public class Curriculum
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer totalNumHours;

    @ManyToOne
    @JoinColumn
    (
        name = "degree_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "DEGREE_ID_FK")
    )
    private Degree degree;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable
    (
        joinColumns = @JoinColumn
        (
            name = "curriculum_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "CURRICULUM_ID_FK")
        ),
        inverseJoinColumns = @JoinColumn
        (
            name = "course_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "COURSE_ID_FK")
        ),
        uniqueConstraints = @UniqueConstraint(columnNames = {"curriculum_id", "course_id"})
    )
    private Set<Course> courses = new HashSet<>();
}