/**
 * Simple payload for a readiness-style status endpoint (no database or downstream checks).
 */
package com.example.microservice.dto;

import java.time.Instant;

public record StatusResponse(String service, String version, String status, Instant timestamp) {
}
