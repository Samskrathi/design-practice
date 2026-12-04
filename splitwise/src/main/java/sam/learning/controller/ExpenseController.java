package sam.learning.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import sam.learning.dto.CreateExpenseDto;
import sam.learning.dto.CreateGroupExpenseDto;
import sam.learning.dto.CreateUserExpenseDto;
import sam.learning.model.Expense;
import sam.learning.model.GroupExpense;
import sam.learning.model.UserExpense;
import sam.learning.service.ExpenseService;

@Component
@AllArgsConstructor
public class ExpenseController {

    private ExpenseService expenseService;

    public Expense createExpense(CreateExpenseDto createExpenseDto) {
        return expenseService.createExpense(createExpenseDto);

    }

    public UserExpense createUserExpense(CreateUserExpenseDto createExpenseDto) {
        return expenseService.createUserExpense(createExpenseDto);

    }

    public GroupExpense createGroupExpense(CreateGroupExpenseDto createGroupExpenseDto) {
        return expenseService.createGroupExpense(createGroupExpenseDto);


    }
}
