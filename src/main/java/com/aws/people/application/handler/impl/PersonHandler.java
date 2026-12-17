package com.aws.people.application.handler.impl;

import com.aws.people.application.dto.request.PersonRequestDto;
import com.aws.people.application.dto.response.PersonResponseDto;
import com.aws.people.application.handler.IPersonHandler;
import com.aws.people.application.mapper.IPersonDtoMapper;
import com.aws.people.domain.api.IPersonServicePort;
import com.aws.people.domain.model.Person;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PersonHandler implements IPersonHandler {

    private final IPersonServicePort personServicePort;
    private final IPersonDtoMapper personDtoMapper;

    @Override
    public PersonResponseDto savePerson(PersonRequestDto personRequestDto) {
        Person saved = personServicePort.savePerson(personDtoMapper.toPerson(personRequestDto));
        return personDtoMapper.toResponse(saved);
    }

    @Override
    public PersonResponseDto getPerson(String identificationNumber) {
        return personDtoMapper.toResponse(personServicePort.getPerson(identificationNumber));
    }
}