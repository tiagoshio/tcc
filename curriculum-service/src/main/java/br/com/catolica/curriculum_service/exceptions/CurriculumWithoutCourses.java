package br.com.catolica.curriculum_service.exceptions;

public class CurriculumWithoutCourses extends RuntimeException
{
    public CurriculumWithoutCourses(String message)
    {
        super(message);
    }
}
