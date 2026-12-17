package com.aws.people.infrastructure.out.jpa.adapter;

import com.aws.people.domain.model.Person;
import com.aws.people.infrastructure.out.jpa.entity.PersonEntity;
import com.aws.people.infrastructure.out.jpa.exception.PersonAlreadyExistsException;
import com.aws.people.infrastructure.out.jpa.exception.PersonNotFoundException;
import com.aws.people.infrastructure.out.jpa.mapper.IPersonEntityMapper;
import com.aws.people.infrastructure.out.jpa.repository.IPersonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

import static com.aws.people.builder.TestDataPersonBuilder.IDENTIFICATION_NUMBER;
import static com.aws.people.builder.TestDataPersonBuilder.NON_EXISTENT_IDENTIFICATION_NUMBER;
import static com.aws.people.domain.model.PersonBuilder.aPerson;
import static com.aws.people.infrastructure.out.jpa.entity.PersonEntityBuilder.aPersonEntity;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonJpaAdapterTest {

    @Mock
    private IPersonRepository personRepository;

    @Mock
    private IPersonEntityMapper personEntityMapper;

    @InjectMocks
    private PersonJpaAdapter personJpaAdapter;

    @Test
    void savePersonReturnsSavedPerson() {
        Person person = aPerson().build();
        PersonEntity entity = aPersonEntity().build();
        when(personEntityMapper.toEntity(person)).thenReturn(entity);
        when(personRepository.save(entity)).thenReturn(entity);
        when(personEntityMapper.toPerson(entity)).thenReturn(person);

        assertThat(personJpaAdapter.savePerson(person)).isEqualTo(person);
        verify(personRepository).save(entity);
    }

    @Test
    void savePersonThrowsAlreadyExistsWhenConstraintIsViolated() {
        Person person = aPerson().build();
        PersonEntity entity = aPersonEntity().build();
        when(personEntityMapper.toEntity(person)).thenReturn(entity);
        when(personRepository.save(entity)).thenThrow(new DataIntegrityViolationException("duplicate key"));

        assertThatThrownBy(() -> personJpaAdapter.savePerson(person))
                .isInstanceOf(PersonAlreadyExistsException.class)
                .hasMessageContaining(IDENTIFICATION_NUMBER);
    }

    @Test
    void findByIdentificationNumberReturnsPerson() {
        Person person = aPerson().build();
        PersonEntity entity = aPersonEntity().build();
        when(personRepository.findByIdentificationNumber(IDENTIFICATION_NUMBER)).thenReturn(Optional.of(entity));
        when(personEntityMapper.toPerson(entity)).thenReturn(person);

        assertThat(personJpaAdapter.findByIdentificationNumber(IDENTIFICATION_NUMBER)).isEqualTo(person);
        verify(personRepository).findByIdentificationNumber(IDENTIFICATION_NUMBER);
    }

    @Test
    void findByIdentificationNumberThrowsNotFoundWhenPersonDoesNotExist() {
        when(personRepository.findByIdentificationNumber(NON_EXISTENT_IDENTIFICATION_NUMBER)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> personJpaAdapter.findByIdentificationNumber(NON_EXISTENT_IDENTIFICATION_NUMBER))
                .isInstanceOf(PersonNotFoundException.class)
                .hasMessageContaining(NON_EXISTENT_IDENTIFICATION_NUMBER);
    }
}