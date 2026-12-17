package com.aws.people.application.handler;

import com.aws.people.application.dto.request.PersonRequestDto;
import com.aws.people.application.dto.response.PersonResponseDto;

public interface IPersonHandler {

    PersonResponseDto savePerson(PersonRequestDto personRequestDto);

    PersonResponseDto getPerson(String identificationNumber);
}