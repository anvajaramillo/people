package com.aws.people.domain.api;

import com.aws.people.domain.model.Person;

public interface IPersonServicePort {

    Person savePerson(Person person);

    Person getPerson(String identificationNumber);
}