package com.sample.jwtsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AbsoluteProofController {
    @GetMapping("/proof-123")
    public String proof() {
        System.out.println("🔥🔥🔥PROOF CONTROLLER HIT 🔥🔥🔥");
        return "THIS IS SPRING BOOT";
    }
}
