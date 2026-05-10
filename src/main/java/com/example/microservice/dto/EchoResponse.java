package com.example.microservice.dto;

/** Mirrors the request text and reports length for quick JSON round-trip checks. */
public record EchoResponse(String echoed, int length) {
}
