package com.aws.people.builder;

import java.time.LocalDateTime;

public class TestDataPersonBuilder {

    public static final String IDENTIFICATION_NUMBER = "1020304050";
    public static final String NON_EXISTENT_IDENTIFICATION_NUMBER = "999";
    public static final String NAME = "Angie";
    public static final String EMAIL = "angie@test.com";
    public static final LocalDateTime CREATED_AT = LocalDateTime.of(2026, 12, 17, 10, 0);

    private TestDataPersonBuilder() {

    }
}
