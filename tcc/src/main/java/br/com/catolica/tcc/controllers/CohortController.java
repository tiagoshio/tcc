package br.com.catolica.tcc.controllers;

import br.com.catolica.tcc.controllers.common.URIGenerator;
import br.com.catolica.tcc.dtos.CreateCohortRequestDto;
import br.com.catolica.tcc.services.CohortService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cohorts")
@RequiredArgsConstructor
public class CohortController implements URIGenerator
{
    private final CohortService cohortService;

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody @Valid CreateCohortRequestDto dto)
    {
        var id = this.cohortService.create(dto);
        var location = generateURI(id);
        return ResponseEntity.created(location).build();
    }
}
