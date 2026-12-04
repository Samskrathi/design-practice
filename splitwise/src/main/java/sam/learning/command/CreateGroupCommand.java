package sam.learning.command;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import sam.learning.controller.GroupController;
import sam.learning.dto.CreateGroupDto;
import sam.learning.model.Group;

import java.util.Arrays;
import java.util.List;

import static sam.learning.command.Commands.CREATE_GROUP;

@Component
@AllArgsConstructor
public class CreateGroupCommand implements Command{

    private GroupController groupController;


    @Override
    public boolean matches(String input) {
        return getCommand(input).equals(CREATE_GROUP);
    }

    @Override
    public void execute(String input) {

        System.out.println("Executing create group command");


        List<String> tokens = getTokens(input);

        List<Long> memberIds = Arrays.stream(tokens.get(3).split(","))
                .map(Long::valueOf)
                .toList();

        CreateGroupDto createGroupDto = CreateGroupDto.builder()
                .name(tokens.get(1))
                .createByUserId(Long.parseLong(tokens.get(2)))
                .memberIds(memberIds)
                .build();

        Group group = groupController.createGroup(createGroupDto);

        System.out.println("Created group with id: " + group.getId());


    }
}
