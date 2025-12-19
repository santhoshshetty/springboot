package com.eazybytes.cards.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ErrorResponseDto {
    private HttpStatusCode errorCode;
    private String errorMsg;
    private String apiPath;
    private LocalDateTime errorTime;
}
