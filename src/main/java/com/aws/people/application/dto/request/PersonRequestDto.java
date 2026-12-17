package com.aws.people.application.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PersonRequestDto(
        @NotBlank(message = "identificationNumber is required")
        @Size(max = 20, message = "identificationNumber must have at most 20 characters")
        String identificationNumber,

        @NotBlank(message = "name is required")
        @Size(max = 150, message = "name must have at most 150 characters")
        String name,

        @NotBlank(message = "email is required")
        @Email(message = "email must be a valid email")
        @Size(max = 150, message = "email must have at most 150 characters")
        String email
) {
}