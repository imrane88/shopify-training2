/**
 * Tiny domain helper so controllers stay thin and logic stays easy to unit test.
 */
package com.example.microservice.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

    /**
     * Builds a greeting; blank names fall back to a generic salutation.
     *
     * @param name optional caller name
     * @return non-empty greeting string
     */
    public String greet(String name) {
        if (name == null || name.isBlank()) {
            return "Hello, world";
        }
        return "Hello, " + name.trim();
    }
}
