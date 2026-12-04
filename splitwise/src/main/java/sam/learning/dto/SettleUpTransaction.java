package sam.learning.dto;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class SettleUpTransaction {
    private Long from;
    private Long to;
    private Double amount;
}
