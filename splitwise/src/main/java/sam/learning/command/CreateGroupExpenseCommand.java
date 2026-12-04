package sam.learning.command;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.controller.ExpenseController;

import static sam.learning.command.Commands.CREATE_GROUP_EXPENSE;

@Service
@AllArgsConstructor
public class CreateGroupExpenseCommand implements Command {

    private ExpenseController expenseController;


    @Override
    public boolean matches(String input) {
        return getCommand(input).equals(CREATE_GROUP_EXPENSE);

    }

    @Override
    public void execute(String input) {



    }
}
