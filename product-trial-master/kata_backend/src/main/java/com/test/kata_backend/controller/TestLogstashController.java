package com.test.kata_backend.controller;

import com.test.kata_backend.dto.response.UserResponse;
import com.test.kata_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/logstash")
@RequiredArgsConstructor
public class TestLogstashController {

    private final UserService userService;

    @GetMapping("/test1")
    public String test() {
        log.info("Test log envoyé vers Logstash");
        log.error("Test erreur");
        return "Logs envoyés !";
    }

    // GET /logstash/search?name=alice : recherche par nom d'utilisateur
    @GetMapping("/search")
    public List<UserResponse> searchUsers(@RequestParam("name") String name) {
        return userService.searchByUsername(name);
    }
}
