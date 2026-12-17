package com.aws.people.infrastructure.input.rest;

import com.aws.people.application.dto.request.PersonRequestDto;
import com.aws.people.application.dto.response.PersonResponseDto;
import com.aws.people.application.handler.IPersonHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/people")
@RequiredArgsConstructor
@Tag(name = "People", description = "Save and query people")
public class PersonRestController {

    private final IPersonHandler personHandler;

    @Operation(summary = "Save a person")
    @PostMapping("")
    public ResponseEntity<PersonResponseDto> savePerson(@Valid @RequestBody PersonRequestDto personRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(personHandler.savePerson(personRequestDto));
    }

    @Operation(summary = "Get a person by identification number")
    @GetMapping("/{identificationNumber}")
    public ResponseEntity<PersonResponseDto> getPerson(@PathVariable String identificationNumber) {
        return ResponseEntity.ok(personHandler.getPerson(identificationNumber));
    }
}