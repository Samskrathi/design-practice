package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.dto.CreateGroupDto;
import sam.learning.model.Group;
import sam.learning.model.User;
import sam.learning.repository.GroupRepository;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@AllArgsConstructor
public class GroupService {

    private GroupRepository groupRepository;
    private UserService userService;

    public Group createGroup(CreateGroupDto createGroupDto) {

        List<User> members = userService.getUsers(createGroupDto.getMemberIds());
        User createUser = userService.getUser(createGroupDto.getCreateByUserId());

        Group group = Group.builder()
                .createBy(createUser)
                .name(createGroupDto.getName())
                .members(members)
                .admins(List.of(createUser))
                .build();

        return groupRepository.save(group);

    }
}
