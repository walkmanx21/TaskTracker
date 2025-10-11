package org.walkmanx21.tasktrackerbackend.controllers;

import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @PostMapping("/user")
    public RequestEntity<String> register(@RequestBody ) {

    }
}
