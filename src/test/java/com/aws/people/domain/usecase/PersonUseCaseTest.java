package com.aws.people.domain.usecase;

import com.aws.people.domain.model.Person;
import com.aws.people.domain.spi.IPersonPersistencePort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.aws.people.builder.TestDataPersonBuilder.IDENTIFICATION_NUMBER;
import static com.aws.people.builder.TestDataPersonBuilder.NON_EXISTENT_IDENTIFICATION_NUMBER;
import static com.aws.people.domain.model.PersonBuilder.aPerson;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonUseCaseTest {

    @Mock
    private IPersonPersistencePort personPersistencePort;

    @InjectMocks
    private PersonUseCase personUseCase;

    @Test
    void savePersonDelegatesToPersistencePort() {
        Person person = aPerson().build();
        when(personPersistencePort.savePerson(person)).thenReturn(person);

        Person result = personUseCase.savePerson(person);

        assertThat(result).isEqualTo(person);
        verify(personPersistencePort).savePerson(person);
    }

    @Test
    void savePersonPropagatesException() {
        Person person = aPerson().build();
        RuntimeException exception = new RuntimeException("already exists");
        when(personPersistencePort.savePerson(person)).thenThrow(exception);

        assertThatThrownBy(() -> personUseCase.savePerson(person))
                .isSameAs(exception);
        verify(personPersistencePort).savePerson(person);
    }

    @Test
    void getPersonDelegatesToPersistencePort() {
        Person person = aPerson().build();
        when(personPersistencePort.findByIdentificationNumber(IDENTIFICATION_NUMBER)).thenReturn(person);

        Person result = personUseCase.getPerson(IDENTIFICATION_NUMBER);

        assertThat(result).isEqualTo(person);
        verify(personPersistencePort).findByIdentificationNumber(IDENTIFICATION_NUMBER);
    }

    @Test
    void getPersonPropagatesException() {
        RuntimeException exception = new RuntimeException("not found");
        when(personPersistencePort.findByIdentificationNumber(NON_EXISTENT_IDENTIFICATION_NUMBER)).thenThrow(exception);

        assertThatThrownBy(() -> personUseCase.getPerson(NON_EXISTENT_IDENTIFICATION_NUMBER))
                .isSameAs(exception);
        verify(personPersistencePort).findByIdentificationNumber(NON_EXISTENT_IDENTIFICATION_NUMBER);
    }
}