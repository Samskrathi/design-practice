package sam.learning.command;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import sam.learning.controller.UserController;
import sam.learning.dto.CreateUserDto;

import java.util.Arrays;
import java.util.List;

import static sam.learning.command.Commands.REGISTER_USER_COMMAND;

@Component
@AllArgsConstructor
public class CreateUserCommand implements Command{

    private UserController userController;

    @Override
    public boolean matches(String input) {

        return getCommand(input).equals(REGISTER_USER_COMMAND);
    }

    @Override
    public void execute(String input) {

        List<String> tokens = getTokens(input);
        CreateUserDto createUserDto = CreateUserDto.builder()
                .name(tokens.get(1))
                .email(tokens.get(2))
                .password(tokens.get(3))
                .phoneNumber(tokens.get(4))
                .build();

        userController.createUser(createUserDto);
    }
}
