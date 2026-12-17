package com.aws.people.domain.spi;

import com.aws.people.domain.model.Person;

public interface IPersonPersistencePort {

    Person savePerson(Person person);

    Person findByIdentificationNumber(String identificationNumber);
}