package sam.learning.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import sam.learning.dto.CreateUserDto;
import sam.learning.model.User;
import sam.learning.service.UserService;

@Component
@AllArgsConstructor
public class UserController {

    private UserService userService;

    public User createUser(CreateUserDto createUserDto) {
        return userService.createUser(createUserDto.toUser());

    }
}
