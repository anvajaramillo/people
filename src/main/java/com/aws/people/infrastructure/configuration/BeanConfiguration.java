package com.aws.people.infrastructure.configuration;

import com.aws.people.domain.api.IPersonServicePort;
import com.aws.people.domain.spi.IPersonPersistencePort;
import com.aws.people.domain.usecase.PersonUseCase;
import com.aws.people.infrastructure.out.jpa.adapter.PersonJpaAdapter;
import com.aws.people.infrastructure.out.jpa.mapper.IPersonEntityMapper;
import com.aws.people.infrastructure.out.jpa.repository.IPersonRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public IPersonPersistencePort personPersistencePort(IPersonRepository personRepository,
                                                        IPersonEntityMapper personEntityMapper) {
        return new PersonJpaAdapter(personRepository, personEntityMapper);
    }

    @Bean
    public IPersonServicePort personServicePort(IPersonPersistencePort personPersistencePort) {
        return new PersonUseCase(personPersistencePort);
    }
}