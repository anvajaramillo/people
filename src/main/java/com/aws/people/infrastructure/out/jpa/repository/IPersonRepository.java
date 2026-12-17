package com.aws.people.infrastructure.out.jpa.repository;

import com.aws.people.infrastructure.out.jpa.entity.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IPersonRepository extends JpaRepository<PersonEntity, String> {

    Optional<PersonEntity> findByIdentificationNumber(String identificationNumber);
}
