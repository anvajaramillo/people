package com.aws.people.infrastructure.input.rest;

import com.aws.people.application.dto.request.PersonRequestDto;
import com.aws.people.application.handler.IPersonHandler;
import com.aws.people.infrastructure.exceptionhandler.ControllerAdvisor;
import com.aws.people.infrastructure.out.jpa.exception.PersonAlreadyExistsException;
import com.aws.people.infrastructure.out.jpa.exception.PersonNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.json.JsonMapper;

import static com.aws.people.application.dto.builder.PersonRequestDtoBuilder.aPersonRequest;
import static com.aws.people.application.dto.builder.PersonResponseDtoBuilder.aPersonResponse;
import static com.aws.people.builder.TestDataPersonBuilder.EMAIL;
import static com.aws.people.builder.TestDataPersonBuilder.IDENTIFICATION_NUMBER;
import static com.aws.people.builder.TestDataPersonBuilder.NAME;
import static com.aws.people.builder.TestDataPersonBuilder.NON_EXISTENT_IDENTIFICATION_NUMBER;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PersonRestController.class)
@Import(ControllerAdvisor.class)
class PersonRestControllerTest {

    private static final String BASE_URL = "/api/v1/people";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JsonMapper jsonMapper;

    @MockitoBean
    private IPersonHandler personHandler;

    @Test
    void savePersonReturnsCreated() throws Exception {
        when(personHandler.savePerson(any(PersonRequestDto.class))).thenReturn(aPersonResponse().build());

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonMapper.writeValueAsString(aPersonRequest().build())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.identificationNumber").value(IDENTIFICATION_NUMBER))
                .andExpect(jsonPath("$.name").value(NAME))
                .andExpect(jsonPath("$.email").value(EMAIL));
    }

    @Test
    void savePersonReturnsBadRequestWhenBodyIsInvalid() throws Exception {
        PersonRequestDto invalidRequest = aPersonRequest()
                .withIdentificationNumber("")
                .withEmail("not-an-email")
                .build();

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.identificationNumber").exists())
                .andExpect(jsonPath("$.email").exists());
    }

    @Test
    void savePersonReturnsConflictWhenPersonAlreadyExists() throws Exception {
        when(personHandler.savePerson(any(PersonRequestDto.class)))
                .thenThrow(new PersonAlreadyExistsException("already exists", new RuntimeException()));

        mockMvc.perform(post(BASE_URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonMapper.writeValueAsString(aPersonRequest().build())))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("already exists"));
    }

    @Test
    void getPersonReturnsOk() throws Exception {
        when(personHandler.getPerson(IDENTIFICATION_NUMBER)).thenReturn(aPersonResponse().build());

        mockMvc.perform(get(BASE_URL + "/" + IDENTIFICATION_NUMBER))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.identificationNumber").value(IDENTIFICATION_NUMBER))
                .andExpect(jsonPath("$.name").value(NAME));
    }

    @Test
    void getPersonReturnsNotFoundWhenPersonDoesNotExist() throws Exception {
        when(personHandler.getPerson(NON_EXISTENT_IDENTIFICATION_NUMBER))
                .thenThrow(new PersonNotFoundException("not found"));

        mockMvc.perform(get(BASE_URL + "/" + NON_EXISTENT_IDENTIFICATION_NUMBER))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("not found"));
    }

    @Test
    void getPersonReturnsInternalServerErrorOnUnexpectedException() throws Exception {
        when(personHandler.getPerson(IDENTIFICATION_NUMBER)).thenThrow(new RuntimeException("boom"));

        mockMvc.perform(get(BASE_URL + "/" + IDENTIFICATION_NUMBER))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.message").value("An unexpected error occurred"));
    }
}