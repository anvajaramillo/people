package com.aws.people.application.mapper;

import com.aws.people.application.dto.request.PersonRequestDto;
import com.aws.people.application.dto.response.PersonResponseDto;
import com.aws.people.domain.model.Person;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface IPersonDtoMapper {

    Person toPerson(PersonRequestDto personRequestDto);

    PersonResponseDto toResponse(Person person);
}