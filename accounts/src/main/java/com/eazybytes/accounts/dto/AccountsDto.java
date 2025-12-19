package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(
        name="Accounts",
        description = "Schema to hold the Account Information"
)
public class AccountsDto {
    @NotEmpty(message="Account number should not be null or empty")
    @Pattern(regexp="(^$|[0-9]{10})",message = "Account Number should be of 10 digit size")
    @Schema(
            name="Account Number"
    )
    private Long accountNumber;
    @NotEmpty(message="Account type should not be null or empty")
    @Schema(
            name="Account Type",
            example="Savings"
    )
    private String accountType;
    @NotEmpty(message = "Branch Address should not be null or empty")
    private String branchAddress;
}
