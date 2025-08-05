package com.teshbytes.accounts.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {

    @NotNull(message = "Name should not be empty")
    @Size(min = 2, max = 30, message = "Name should be between 2 to 30 characters")
    private String name;

    @NotNull(message = "Email should not be empty")
    @Email(message = "Email should be valid")
    private String email;

    @NotNull(message = "Mobile number should not be empty")
    @Pattern(regexp = "($|[0-9]{10})", message = "Mobile number should be in 10 digits numeric value")
    private String mobileNumber;

    private AccountsDto accountsDto;
}
