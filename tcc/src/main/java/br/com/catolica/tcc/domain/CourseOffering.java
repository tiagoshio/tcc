package br.com.catolica.tcc.domain;

import jakarta.persistence.*;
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
    name = "course_offerings",
    uniqueConstraints =
    {
        @UniqueConstraint
        (
            name = "UNIQUE_COURSE_OFFERING_PER_COHORT",
            columnNames = {"degree_id", "course_id"}
        )
    }
)
public class CourseOffering
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "cohort_id")
    private Cohort cohort;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "semester_id", nullable = false)
    private Semester semester;
}
