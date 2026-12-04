package sam.learning.dto;

import lombok.Builder;
import lombok.Data;
import sam.learning.model.ExpenseType;

@Data
@Builder
public class CreateUserExpenseDto {

    private Long expenseId;
    private Double amount;
    private Long userId;
    private ExpenseType type;

}
