package org.walkmanx21.tasktrackerbackend.validation;

import lombok.extern.slf4j.Slf4j;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.walkmanx21.tasktrackerbackend.dto.ErrorResponseDto;

import java.util.List;
import java.util.Objects;

@RestControllerAdvice
@Component
@Slf4j
public class RestExceptionHandler {

    @ExceptionHandler(BindException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponseDto handleBindException(BindException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        List<String> errors = fieldErrors.stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();
        return errorResponseDtoBuilder(errors);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponseDto handleConstraintViolationException(ConstraintViolationException e) {
        ErrorResponseDto responseDto = new ErrorResponseDto();
        if (Objects.equals(e.getConstraintName(), "users_username_key")) {
            responseDto.setMessage("Пользователь с данным username уже существует");
        }
        if (Objects.equals(e.getConstraintName(), "users_email_key")) {
            responseDto.setMessage("Пользователь с данным email уже существует");
        }
        return responseDto;
    }

    private ErrorResponseDto errorResponseDtoBuilder(List<String> errors) {
        StringBuilder builder = new StringBuilder();
        errors.forEach(error -> builder.append(error).append("; "));
        return new ErrorResponseDto(builder.toString());
    }
}
