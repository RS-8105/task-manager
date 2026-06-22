package com.rushi.taskmanager.dto;

import jakarta.validation.constraints.*;

public record RegisterRequest( @NotBlank
                               String name,
                               @Email @NotBlank
                               String email,
                               @Size(min = 6, max = 12) @NotBlank
                               String password)
{

}
