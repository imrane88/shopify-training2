/**
 * REST surface intended for quick manual checks (curl, browser, Postman).
 *
 * <p>Endpoints are intentionally trivial so the project stays easy to read and extend.
 */
package com.example.microservice.controller;

import com.example.microservice.dto.EchoRequest;
import com.example.microservice.dto.EchoResponse;
import com.example.microservice.dto.StatusResponse;
import com.example.microservice.service.GreetingService;
import jakarta.validation.Valid;
import java.time.Instant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ApiController {

    private final GreetingService greetingService;

    @Value("${spring.application.name:mini-microservice}")
    private String applicationName;

    public ApiController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    /**
     * GET /api/v1/hello?name=Ada
     */
    @GetMapping("/hello")
    public ResponseEntity<String> hello(@RequestParam(required = false) String name) {
        return ResponseEntity.ok(greetingService.greet(name));
    }

    /**
     * GET /api/v1/status
     */
    @GetMapping("/status")
    public ResponseEntity<StatusResponse> status() {
        var body = new StatusResponse(
                applicationName,
                "0.0.1-SNAPSHOT",
                "UP",
                Instant.now());
        return ResponseEntity.ok(body);
    }

    /**
     * POST /api/v1/echo
     */
    @PostMapping("/echo")
    public ResponseEntity<EchoResponse> echo(@Valid @RequestBody EchoRequest request) {
        String text = request.message();
        var body = new EchoResponse(text, text.length());
        return ResponseEntity.ok(body);
    }
}
