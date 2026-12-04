package sam.learning.command;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import sam.learning.controller.ExpenseController;
import sam.learning.dto.CreateExpenseDto;
import sam.learning.model.Expense;

import java.util.Arrays;
import java.util.List;

import static sam.learning.command.Commands.CREATE_EXPENSE;

@Component
@AllArgsConstructor
public class CreateExpenseCommand implements Command {

    private ExpenseController expenseController;

    @Override
    public boolean matches(String input) {
        return getCommand(input).equals(CREATE_EXPENSE);
    }

    @Override
    public void execute(String input) {

        System.out.println("Executing create expense command");


        List<String> tokens = getTokens(input);

        List<Long> userIds = Arrays.stream(tokens.get(3).split(","))
                .map(Long::valueOf)
                .toList();


        CreateExpenseDto createExpenseDto = CreateExpenseDto.builder()
                .description(tokens.get(1))
                .amount(Double.valueOf(tokens.get(2)))
                .userIds(userIds)
                .build();

        Expense expense = expenseController.createExpense(createExpenseDto);

        System.out.println("Created expense with id: " + expense.getId());


    }
}
