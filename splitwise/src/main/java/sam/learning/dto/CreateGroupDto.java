package sam.learning.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class CreateGroupDto {

    private String name;
    private List<Long> memberIds;
    private Long createByUserId;
}
