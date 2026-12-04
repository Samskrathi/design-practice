package sam.learning.command;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.controller.ExpenseController;
import sam.learning.dto.CreateExpenseDto;
import sam.learning.dto.CreateUserExpenseDto;
import sam.learning.model.Expense;
import sam.learning.model.ExpenseType;
import sam.learning.model.UserExpense;

import java.util.Arrays;
import java.util.List;

import static sam.learning.command.Commands.CREATE_USER_EXPENSE;

@Service
@AllArgsConstructor
public class CreateUserExpenseCommand implements Command {

    private ExpenseController expenseController;


    @Override
    public boolean matches(String input) {
       return getCommand(input).equals(CREATE_USER_EXPENSE);
    }

    @Override
    public void execute(String input) {

        System.out.println("Executing create expense command");

        List<String> tokens = getTokens(input);

        CreateUserExpenseDto createExpenseDto = CreateUserExpenseDto.builder()
                .amount(Double.valueOf(tokens.get(1)))
                .userId(Long.parseLong(tokens.get(2)))
                .expenseId(Long.parseLong(tokens.get(3)))
                .type(ExpenseType.valueOf(tokens.get(4).toUpperCase()))
                .build();

        UserExpense expense = expenseController.createUserExpense(createExpenseDto);

        System.out.println("Created user expense with id: " + expense.getId());

    }
}
