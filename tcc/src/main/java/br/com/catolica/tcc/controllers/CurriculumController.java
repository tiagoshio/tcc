package br.com.catolica.tcc.controllers;

import br.com.catolica.tcc.controllers.common.URIGenerator;
import br.com.catolica.tcc.dtos.CreateCurriculumRequestDto;
import br.com.catolica.tcc.dtos.CurriculumResponseDto;
import br.com.catolica.tcc.services.CurriculumService;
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
    private final CurriculumService curriculumService;

    @PostMapping
    public ResponseEntity<Void> createCurriculum(@RequestBody @Valid CreateCurriculumRequestDto dto)
    {
        var id = this.curriculumService.create(dto);
        var location = generateURI(id);
        return ResponseEntity.created(location).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurriculumResponseDto> getCurriculum(@PathVariable("id") @Valid UUID id)
    {
        return ResponseEntity.ok(this.curriculumService.get(id));
    }
}
