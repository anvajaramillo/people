package com.aws.people.application.dto.builder;

import com.aws.people.application.dto.request.PersonRequestDto;
import com.aws.people.builder.TestDataPersonBuilder;

public class PersonRequestDtoBuilder {

    private String identificationNumber = TestDataPersonBuilder.IDENTIFICATION_NUMBER;
    private String name = TestDataPersonBuilder.NAME;
    private String email = TestDataPersonBuilder.EMAIL;

    private PersonRequestDtoBuilder() {
    }

    public static PersonRequestDtoBuilder aPersonRequest() {
        return new PersonRequestDtoBuilder();
    }

    public PersonRequestDtoBuilder withIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
        return this;
    }

    public PersonRequestDtoBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public PersonRequestDtoBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public PersonRequestDto build() {
        return new PersonRequestDto(identificationNumber, name, email);
    }
}
