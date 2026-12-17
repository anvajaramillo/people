package com.aws.people.application.handler;

import com.aws.people.application.dto.request.PersonRequestDto;
import com.aws.people.application.dto.response.PersonResponseDto;
import com.aws.people.application.handler.impl.PersonHandler;
import com.aws.people.application.mapper.IPersonDtoMapper;
import com.aws.people.domain.api.IPersonServicePort;
import com.aws.people.domain.model.Person;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static com.aws.people.application.dto.builder.PersonRequestDtoBuilder.aPersonRequest;
import static com.aws.people.application.dto.builder.PersonResponseDtoBuilder.aPersonResponse;
import static com.aws.people.builder.TestDataPersonBuilder.IDENTIFICATION_NUMBER;
import static com.aws.people.builder.TestDataPersonBuilder.NON_EXISTENT_IDENTIFICATION_NUMBER;
import static com.aws.people.domain.model.PersonBuilder.aPerson;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PersonHandlerTest {

    @Mock
    private IPersonServicePort personServicePort;

    @Mock
    private IPersonDtoMapper personDtoMapper;

    @InjectMocks
    private PersonHandler personHandler;

    @Test
    void savePersonMapsAndReturnsResponse() {
        PersonRequestDto request = aPersonRequest().build();
        Person person = aPerson().build();
        PersonResponseDto response = aPersonResponse().build();
        when(personDtoMapper.toPerson(request)).thenReturn(person);
        when(personServicePort.savePerson(person)).thenReturn(person);
        when(personDtoMapper.toResponse(person)).thenReturn(response);

        assertThat(personHandler.savePerson(request)).isEqualTo(response);
    }

    @Test
    void savePersonPropagatesException() {
        PersonRequestDto request = aPersonRequest().build();
        Person person = aPerson().build();
        RuntimeException exception = new RuntimeException("already exists");
        when(personDtoMapper.toPerson(request)).thenReturn(person);
        when(personServicePort.savePerson(person)).thenThrow(exception);

        assertThatThrownBy(() -> personHandler.savePerson(request))
                .isSameAs(exception);
        verify(personDtoMapper, never()).toResponse(any());
    }

    @Test
    void getPersonMapsAndReturnsResponse() {
        Person person = aPerson().build();
        PersonResponseDto response = aPersonResponse().build();
        when(personServicePort.getPerson(IDENTIFICATION_NUMBER)).thenReturn(person);
        when(personDtoMapper.toResponse(person)).thenReturn(response);

        assertThat(personHandler.getPerson(IDENTIFICATION_NUMBER)).isEqualTo(response);
    }

    @Test
    void getPersonPropagatesException() {
        RuntimeException exception = new RuntimeException("not found");
        when(personServicePort.getPerson(NON_EXISTENT_IDENTIFICATION_NUMBER)).thenThrow(exception);

        assertThatThrownBy(() -> personHandler.getPerson(NON_EXISTENT_IDENTIFICATION_NUMBER))
                .isSameAs(exception);
        verify(personDtoMapper, never()).toResponse(any());
    }
}