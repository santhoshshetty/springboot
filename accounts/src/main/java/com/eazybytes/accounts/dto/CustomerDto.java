package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(
        name="Customer",
        description = "Schema to hold the Customer and Account Information"
)
public class CustomerDto {
    @NotEmpty(message = "Name can not be null or empty")
    @Schema(
            name="Name", example = "John Doe"
    )
    private String name;
    @NotEmpty(message="Email can not be null or empty")
    @Email(message = "Email should be a valid value")
    @Schema(
            name="Email",
            example = "johndoe@gmail.com"
    )
    private String email;
    @NotEmpty
    @Pattern(regexp = "(^$|[0-9]{10})",message="Mobile Number should be 10 digits")
    private String mobileNumber;
    private AccountsDto accountsDto;
}
