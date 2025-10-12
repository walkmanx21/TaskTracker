package org.walkmanx21.tasktrackerbackend.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.RequestEntity;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.walkmanx21.tasktrackerbackend.dto.UserRequestDto;
import org.walkmanx21.tasktrackerbackend.services.AuthService;
import org.walkmanx21.tasktrackerbackend.validation.UserRequestDtoValidator;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final UserRequestDtoValidator userRequestDtoValidator;
    private final AuthService authService;

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        binder.addValidators(userRequestDtoValidator);
    }

    @PostMapping("/user")
    public RequestEntity<String> register(@RequestBody @Valid UserRequestDto userRequestDto) {
        authService.register(userRequestDto);
        return null;
    }
}
