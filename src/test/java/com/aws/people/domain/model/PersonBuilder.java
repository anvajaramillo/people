package com.aws.people.domain.model;

import com.aws.people.builder.TestDataPersonBuilder;

public class PersonBuilder {

    private String identificationNumber = TestDataPersonBuilder.IDENTIFICATION_NUMBER;
    private String name = TestDataPersonBuilder.NAME;
    private String email = TestDataPersonBuilder.EMAIL;

    private PersonBuilder() {
    }

    public static PersonBuilder aPerson() {
        return new PersonBuilder();
    }

    public PersonBuilder withIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
        return this;
    }

    public PersonBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public PersonBuilder withEmail(String email) {
        this.email = email;
        return this;
    }

    public Person build() {
        return new Person(identificationNumber, name, email);
    }
}
