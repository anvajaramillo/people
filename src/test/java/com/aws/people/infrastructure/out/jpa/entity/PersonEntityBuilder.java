package com.aws.people.infrastructure.out.jpa.entity;

import com.aws.people.builder.TestDataPersonBuilder;

import java.time.LocalDateTime;

public class PersonEntityBuilder {

    private final Long id = 1L;
    private String identificationNumber = TestDataPersonBuilder.IDENTIFICATION_NUMBER;
    private String name = TestDataPersonBuilder.NAME;
    private String email = TestDataPersonBuilder.EMAIL;
    private LocalDateTime createdAt = TestDataPersonBuilder.CREATED_AT;

    private PersonEntityBuilder() {
    }

    public static PersonEntityBuilder aPersonEntity() {
        return new PersonEntityBuilder();
    }

    public PersonEntityBuilder withIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
        return this;
    }

    public PersonEntityBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public PersonEntityBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public PersonEntityBuilder withCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public PersonEntity build() {
        return new PersonEntity(id, identificationNumber, name, email, createdAt);
    }
}
