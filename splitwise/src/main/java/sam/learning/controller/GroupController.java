package sam.learning.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import sam.learning.dto.CreateGroupDto;
import sam.learning.model.Group;
import sam.learning.service.GroupService;

@Component
@AllArgsConstructor
public class GroupController {

    private GroupService groupService;

    public Group createGroup(CreateGroupDto createGroupDto) {
        return groupService.createGroup(createGroupDto);

    }


}
