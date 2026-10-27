CREATE TABLE degrees
(
     id UUID PRIMARY KEY,
     name VARCHAR(255) NOT NULL,
     num_semesters INTEGER NOT NULL
);

CREATE TABLE courses
(
     id UUID PRIMARY KEY,
     name VARCHAR(255) NOT NULL,
     num_hours INTEGER NOT NULL
);

CREATE TABLE curriculums
(
     id UUID PRIMARY KEY,
     name VARCHAR(255) NOT NULL,
     total_num_hours INTEGER NOT NULL,
     degree_id UUID,

     CONSTRAINT degree_id_fk FOREIGN KEY (degree_id) REFERENCES degrees (id)
);

CREATE TABLE curriculums_courses
(
     curriculum_id UUID NOT NULL,
     course_id UUID NOT NULL,

     CONSTRAINT curriculum_id_fk FOREIGN KEY (curriculum_id) REFERENCES curriculums (id),

     CONSTRAINT course_id_fk FOREIGN KEY (course_id) REFERENCES courses (id),

     CONSTRAINT uk_curriculums_courses UNIQUE (curriculum_id, course_id)
);