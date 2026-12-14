ALTER TABLE courses RENAME COLUMN num_hours TO workload;
ALTER TABLE curriculums RENAME COLUMN total_num_hours TO total_workload;
ALTER TABLE degree_programs RENAME COLUMN num_semesters TO duration_in_semesters;