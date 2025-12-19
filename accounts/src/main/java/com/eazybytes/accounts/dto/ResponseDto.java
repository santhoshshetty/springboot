package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name="Response",
        description = "Schema to hold Successful Information"
)
public class ResponseDto {
    @Schema(
            name="Status Code",
            description = "Schema to hold the successful status code"
    )
    private String statusCode;
    private String statusMsg;
}
