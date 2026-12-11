package br.com.catolica.tcc.handlers;

import br.com.catolica.tcc.dtos.ErrorResponseDto;
import br.com.catolica.tcc.dtos.FieldErrorDto;
import br.com.catolica.tcc.exceptions.OnlyCohortPerDegreeProgramAndEntrySemester;
import br.com.catolica.tcc.exceptions.TotalNumHoursDontMatchException;
import br.com.catolica.tcc.exceptions.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handlerMethodArgumentNotValidException(MethodArgumentNotValidException ex)
    {
        var fieldErrorDtos = ex.getFieldErrors()
            .stream()
            .map(err -> new FieldErrorDto(err.getField(), err.getDefaultMessage()))
            .toList();

        var errorResponseDto = new ErrorResponseDto(400, "", fieldErrorDtos);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDto);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handlerNotFoundException(NotFoundException ex)
    {
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(new ErrorResponseDto(404, ex.getMessage(), List.of()));
    }

    @ExceptionHandler(TotalNumHoursDontMatchException.class)
    public ResponseEntity<ErrorResponseDto> handlerConflictCurriculumTotalNumHoursException
        (TotalNumHoursDontMatchException ex)
    {
        return ResponseEntity
            .status(HttpStatus.UNPROCESSABLE_CONTENT)
            .body(new ErrorResponseDto(422, ex.getMessage(), List.of()));
    }

    @ExceptionHandler(OnlyCohortPerDegreeProgramAndEntrySemester.class)
    public ResponseEntity<ErrorResponseDto> handlerOnlyCohortPerDegreeProgramAndEntrySemester
        (OnlyCohortPerDegreeProgramAndEntrySemester ex)
    {
        return ResponseEntity
            .status(HttpStatus.UNPROCESSABLE_CONTENT)
            .body(new ErrorResponseDto(422, ex.getMessage(), List.of()));
    }
}
