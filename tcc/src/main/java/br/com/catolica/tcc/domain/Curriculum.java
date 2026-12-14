package br.com.catolica.tcc.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@RequiredArgsConstructor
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
    private Integer totalWorkload;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn
    (
        name = "degree_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "DEGREE_ID_FK")
    )
    private DegreeProgram degree;

    @OneToMany
    (
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    @JoinColumn(name = "curriculum_id", nullable = false)
    private Set<Course> courses = new HashSet<>();
}