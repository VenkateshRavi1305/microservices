package com.teshbytes.accounts.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountsDto {

    @NotNull(message = "Mobile number should not be empty")
    @Pattern(regexp = "($|[0-9]{10})", message = "Mobile number should be in 10 digits numeric value")
    private Long accountNumber;

    @NotNull(message="Account type should not be empty")
    private String accountType;

    @NotNull(message = "Branch address should not be empty")
    private String branchAddress;


}
