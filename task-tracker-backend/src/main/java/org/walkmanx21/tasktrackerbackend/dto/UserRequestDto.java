package org.walkmanx21.tasktrackerbackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequestDto {

    @NotBlank(message = "Поле username не должно быть пустым, состоять из пробелов")
    @Size(min = 2, max = 20, message = "Поле username должно быть размером от 2 до 20 символов")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Поле username должно состоять из латинских букв и цифр")
    private String username;

    @NotBlank(message = "Поле email не должно быть пустым, состоять из пробелов")
    @Email(message = "Поле email должно иметь формат электронной почты")
    @Pattern(
            regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "Некорректный email. Должен содержать домен верхнего уровня (например, .com, .ru, .org)"
    )
    private String email;

    @NotBlank(message = "Поле password не должно быть пустым, состоять из пробелов")
    @Size(min = 5, max = 20, message = "Поле password должно быть размером от 5 до 20 символов")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Поле password должно состоять из латинских букв и цифр")
    private String password;

    @NotBlank(message = "Поле password не должно быть пустым, состоять из пробелов")
    @Size(min = 5, max = 20, message = "Поле password должно быть размером от 5 до 20 символов")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "Поле password должно состоять из латинских букв и цифр")
    private String repeatPassword;

}
