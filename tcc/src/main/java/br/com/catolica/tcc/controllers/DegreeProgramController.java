package br.com.catolica.tcc.controllers;

import br.com.catolica.tcc.controllers.common.URIGenerator;
import br.com.catolica.tcc.dtos.CreateDegreeProgramRequestDto;
import br.com.catolica.tcc.dtos.DegreeProgramResponseDto;
import br.com.catolica.tcc.services.DegreeProgramService;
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
public class DegreeProgramController implements URIGenerator
{
    private final DegreeProgramService degreeProgramService;

    @PostMapping
    public ResponseEntity<Void> createDegree(@RequestBody @Valid CreateDegreeProgramRequestDto dto)
    {
        var id = degreeProgramService.createDegree(dto);
        var location = generateURI(id);
        return ResponseEntity.created(location).build();
    }

    @GetMapping
    public ResponseEntity<List<DegreeProgramResponseDto>> getDegrees()
    {
        var degrees = degreeProgramService.getDegrees();
        return ResponseEntity.status(HttpStatus.OK).body(degrees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DegreeProgramResponseDto> getDegree(@PathVariable("id") UUID id)
    {
        var degree = degreeProgramService.getDegree(id);
        return ResponseEntity.ok(degree);
    }
}
