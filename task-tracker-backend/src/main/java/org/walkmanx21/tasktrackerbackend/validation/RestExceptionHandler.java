package org.walkmanx21.tasktrackerbackend.validation;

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

@RestControllerAdvice
@Component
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

    private ErrorResponseDto errorResponseDtoBuilder(List<String> errors) {
        StringBuilder builder = new StringBuilder();
        errors.forEach(error -> builder.append(error).append("; "));
        return new ErrorResponseDto(builder.toString());
    }
}
