/**
 * Request body for POST echo — demonstrates JSON in/out on a small service.
 */
package com.example.microservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EchoRequest(
        @NotBlank @Size(max = 200) String message
) {
}
