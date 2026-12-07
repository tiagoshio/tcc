package br.com.catolica.tcc.domain;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table
(
    name = "cohorts",
    uniqueConstraints =
    {
        @UniqueConstraint
        (
            name = "UNIQUE_DEGREE_ENTRY_SEMESTER",
            columnNames = {"degree_id", "entry_semester_id"}
        )
    }
)
public class Cohort
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "degree_id", nullable = false)
    private DegreeProgram degreeProgram;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entry_semester_id", nullable = false)
    private Semester entrySemester;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curriculum_id", nullable = false)
    private Curriculum curriculum;
}