package com.eazybytes.loans.dto;

import lombok.*;

@Data
@AllArgsConstructor @NoArgsConstructor
public class ResponseDto {
    private String statusCode;
    private String statusMsg;
}
