package com.aws.people.domain.usecase;

import com.aws.people.domain.api.IPersonServicePort;
import com.aws.people.domain.model.Person;
import com.aws.people.domain.spi.IPersonPersistencePort;

public class PersonUseCase implements IPersonServicePort {

    private final IPersonPersistencePort personPersistencePort;

    public PersonUseCase(IPersonPersistencePort personPersistencePort) {
        this.personPersistencePort = personPersistencePort;
    }

    @Override
    public Person savePerson(Person person) {
        return personPersistencePort.savePerson(person);
    }

    @Override
    public Person getPerson(String identificationNumber) {
        return personPersistencePort.findByIdentificationNumber(identificationNumber);
    }
}