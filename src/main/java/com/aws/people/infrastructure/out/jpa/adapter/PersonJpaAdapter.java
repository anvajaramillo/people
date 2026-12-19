package com.aws.people.infrastructure.out.jpa.adapter;

import com.aws.people.domain.model.Person;
import com.aws.people.domain.spi.IPersonPersistencePort;
import com.aws.people.infrastructure.out.jpa.exception.PersonAlreadyExistsException;
import com.aws.people.infrastructure.out.jpa.exception.PersonNotFoundException;
import com.aws.people.infrastructure.out.jpa.mapper.IPersonEntityMapper;
import com.aws.people.infrastructure.out.jpa.repository.IPersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;

@RequiredArgsConstructor
public class PersonJpaAdapter implements IPersonPersistencePort {

    private static final String PERSON_NOT_FOUND_MESSAGE = "no se encuentra la persona con el documento de identidad %s";
    private static final String ALREADY_EXISTS_MESSAGE = "ya existe una persona con el documento de identidad %s";

    private final IPersonRepository personRepository;
    private final IPersonEntityMapper personEntityMapper;

    @Override
    public Person savePerson(Person person) {
        try {
            return personEntityMapper.toPerson(personRepository.save(personEntityMapper.toEntity(person)));
        } catch (DataIntegrityViolationException ex) {
            throw new PersonAlreadyExistsException(ALREADY_EXISTS_MESSAGE.formatted(person.identificationNumber()), ex);
        }
    }

    @Override
    public Person findByIdentificationNumber(String identificationNumber) {
        return personRepository.findByIdentificationNumber(identificationNumber)
                .map(personEntityMapper::toPerson)
                .orElseThrow(() -> new PersonNotFoundException(PERSON_NOT_FOUND_MESSAGE.formatted(identificationNumber)));
    }
}