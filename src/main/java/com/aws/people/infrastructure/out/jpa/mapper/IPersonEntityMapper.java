package com.aws.people.infrastructure.out.jpa.mapper;

import com.aws.people.domain.model.Person;
import com.aws.people.infrastructure.out.jpa.entity.PersonEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface IPersonEntityMapper {

    @Mapping(target = "createdAt", ignore = true)
    PersonEntity toEntity(Person person);

    Person toPerson(PersonEntity personEntity);
}