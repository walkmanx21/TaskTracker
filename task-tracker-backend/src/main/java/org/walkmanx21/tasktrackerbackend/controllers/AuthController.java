package org.walkmanx21.tasktrackerbackend.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.RequestEntity;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.walkmanx21.tasktrackerbackend.dto.UserRequestDto;
import org.walkmanx21.tasktrackerbackend.validation.UserRequestDtoValidator;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final UserRequestDtoValidator userRequestDtoValidator;

    @InitBinder
    protected void initBinder(WebDataBinder binder) {
        binder.addValidators(userRequestDtoValidator);
    }

    @PostMapping("/user")
    public RequestEntity<String> register(@RequestBody @Valid UserRequestDto userRequestDto) {
        System.out.println();
        return null;
    }
}
