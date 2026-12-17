package com.aws.people.application.dto.builder;

import com.aws.people.application.dto.response.PersonResponseDto;
import com.aws.people.builder.TestDataPersonBuilder;

public class PersonResponseDtoBuilder {

    private String identificationNumber = TestDataPersonBuilder.IDENTIFICATION_NUMBER;
    private String name = TestDataPersonBuilder.NAME;
    private String email = TestDataPersonBuilder.EMAIL;

    private PersonResponseDtoBuilder() {
    }

    public static PersonResponseDtoBuilder aPersonResponse() {
        return new PersonResponseDtoBuilder();
    }

    public PersonResponseDtoBuilder withIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
        return this;
    }

    public PersonResponseDtoBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public PersonResponseDtoBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public PersonResponseDto build() {
        return new PersonResponseDto(identificationNumber, name, email);
    }
}
