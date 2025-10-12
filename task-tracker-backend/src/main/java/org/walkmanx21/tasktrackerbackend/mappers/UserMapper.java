package org.walkmanx21.tasktrackerbackend.mappers;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import org.walkmanx21.tasktrackerbackend.dto.UserRequestDto;
import org.walkmanx21.tasktrackerbackend.models.User;

@Component
public class UserMapper {

    private final ModelMapper modelMapper = new ModelMapper();

    public User convertToUser(UserRequestDto userRequestDto) {
        return modelMapper.map(userRequestDto, User.class);
    }
}
