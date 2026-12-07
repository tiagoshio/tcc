CREATE TABLE degree_programs
(
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    num_semesters INTEGER NOT NULL
);

CREATE TABLE semesters
(
   id UUID PRIMARY KEY,
   label VARCHAR(255) NOT NULL,
   year INTEGER NOT NULL,
   semester INTEGER NOT NULL,
   CONSTRAINT UNIQUE_SEMESTER UNIQUE (year, semester)
);

CREATE TABLE curriculums
(
     id UUID PRIMARY KEY,
     name VARCHAR(255) NOT NULL,
     total_num_hours INTEGER NOT NULL,
     degree_id UUID NOT NULL,
     CONSTRAINT DEGREE_ID_FK FOREIGN KEY (degree_id) REFERENCES degree_programs (id)
);

CREATE TABLE courses
(
     id UUID PRIMARY KEY,
     name VARCHAR(255) NOT NULL,
     num_hours INTEGER NOT NULL,
     curriculum_id UUID NOT NULL,
     CONSTRAINT FK_COURSES_CURRICULUM FOREIGN KEY (curriculum_id) REFERENCES curriculums (id)
);

CREATE TABLE cohorts
(
     id UUID PRIMARY KEY,
     name VARCHAR(255) NOT NULL,
     degree_id UUID NOT NULL,
     entry_semester_id UUID NOT NULL,
     curriculum_id UUID NOT NULL,
     CONSTRAINT UNIQUE_DEGREE_ENTRY_SEMESTER UNIQUE (degree_id, entry_semester_id),
     CONSTRAINT FK_COHORTS_DEGREE FOREIGN KEY (degree_id) REFERENCES degree_programs (id),
     CONSTRAINT FK_COHORTS_SEMESTER FOREIGN KEY (entry_semester_id) REFERENCES semesters (id),
     CONSTRAINT FK_COHORTS_CURRICULUM FOREIGN KEY (curriculum_id) REFERENCES curriculums (id)
);

CREATE TABLE course_offerings
(
      id          UUID PRIMARY KEY,
      cohort_id   UUID,
      course_id   UUID,
      semester_id UUID NOT NULL,
      CONSTRAINT UNIQUE_COURSE_OFFERING_PER_COHORT UNIQUE (cohort_id, course_id),
      CONSTRAINT FK_OFFERINGS_COHORT   FOREIGN KEY (cohort_id)   REFERENCES cohorts (id),
      CONSTRAINT FK_OFFERINGS_COURSE   FOREIGN KEY (course_id)   REFERENCES courses (id),
      CONSTRAINT FK_OFFERINGS_SEMESTER FOREIGN KEY (semester_id) REFERENCES semesters (id)
);