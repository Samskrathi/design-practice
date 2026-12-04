package sam.learning.dto;

import lombok.Getter;
import sam.learning.model.Language;

import java.time.LocalDateTime;

@Getter
public class CreateShowRequest {
    private Long screenId;
    private Long movieId;
    private LocalDateTime startTime;
    private Language language;
}
