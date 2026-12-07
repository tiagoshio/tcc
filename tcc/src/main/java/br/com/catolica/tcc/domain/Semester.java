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
    name = "semesters",
    uniqueConstraints =
    {
        @UniqueConstraint
        (
            name = "UNIQUE_SEMESTER",
            columnNames = {"year", "semester"}
        )
    }
)
public class Semester
{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String label;

    @Column(nullable = false)
    private Integer year;

    @Column(nullable = false)
    private Integer semester;
}
