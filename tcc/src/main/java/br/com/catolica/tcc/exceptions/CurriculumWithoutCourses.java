package br.com.catolica.tcc.exceptions;

public class CurriculumWithoutCourses extends RuntimeException
{
    public CurriculumWithoutCourses(String message)
    {
        super(message);
    }
}
