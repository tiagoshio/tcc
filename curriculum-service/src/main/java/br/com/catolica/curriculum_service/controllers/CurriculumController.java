package br.com.catolica.curriculum_service.controllers;

import br.com.catolica.curriculum_service.controllers.common.URIGenerator;
import br.com.catolica.curriculum_service.dtos.CreateCurriculumRequestDto;
import br.com.catolica.curriculum_service.dtos.CurriculumResponseDto;
import br.com.catolica.curriculum_service.services.CurriculumService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/curriculums")
@RequiredArgsConstructor
public class CurriculumController implements URIGenerator
{
    private final CurriculumService service;

    @PostMapping
    public ResponseEntity<Void> createCurriculum(@RequestBody @Valid CreateCurriculumRequestDto dto)
    {
        var id = service.createCurriculum(dto);
        var location = generateURI(id);
        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurriculumResponseDto> getCurriculum(@PathVariable("id") @Valid UUID id)
    {
        return ResponseEntity.ok(service.getCurriculum(id));
    }
}
