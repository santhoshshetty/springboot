package com.eazybytes.loans.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor
public class LoansDto {
    @NotEmpty(message = "Mobile Number can not be empty")
    @Pattern(regexp="(^$|[0-9]{10})", message = "Mobile Number should be in right format")
    private String mobileNumber;
    @NotEmpty(message="Loan Number can not be empty")
    private String loanNumber;
    @NotEmpty(message = "Loan Type can not be empty")
    private String loanType;
    @Positive(message = "Total Loan must be more than Zero")
    private int totalLoan;
    @PositiveOrZero(message = "Amount paid must be either zero or higher")
    private int amountPaid;
    @Positive(message = "Outstanding amount must be more than zero")
    private int outstandingAmount;
}
