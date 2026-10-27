package br.com.catolica.curriculum_service.controllers;

import br.com.catolica.curriculum_service.controllers.common.URIGenerator;
import br.com.catolica.curriculum_service.dtos.CreateDegreeRequestDto;
import br.com.catolica.curriculum_service.dtos.DegreeResponseDto;
import br.com.catolica.curriculum_service.services.DegreeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/degrees")
@RequiredArgsConstructor
public class DegreeController implements URIGenerator
{
    private final DegreeService degreeService;

    @PostMapping
    public ResponseEntity<Void> createDegree(@RequestBody @Valid CreateDegreeRequestDto dto)
    {
        var id = degreeService.createDegree(dto);
        var location = generateURI(id);
        return ResponseEntity.created(location).build();
    }

    @GetMapping
    public ResponseEntity<List<DegreeResponseDto>> getDegrees()
    {
        var degrees = degreeService.getDegrees();
        return ResponseEntity.status(HttpStatus.OK).body(degrees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DegreeResponseDto> getDegree(@PathVariable("id") UUID id)
    {
        var degree = degreeService.getDegree(id);
        return ResponseEntity.ok(degree);
    }
}
