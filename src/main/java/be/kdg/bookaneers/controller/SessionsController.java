package be.kdg.bookaneers.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/sessions")
public class SessionsController {
    private final UUID sessionID;

    public SessionsController() {
        this.sessionID = UUID.randomUUID();
    }

    @GetMapping
    public UUID getSession() {
        return sessionID;
    }
}
