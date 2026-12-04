package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.dto.CreateExpenseDto;
import sam.learning.dto.CreateGroupExpenseDto;
import sam.learning.dto.CreateUserExpenseDto;
import sam.learning.exception.ExpenseNotFoundException;
import sam.learning.model.*;
import sam.learning.repository.ExpenseRepository;

import java.util.List;

@Service
@AllArgsConstructor
public class ExpenseService {

    private ExpenseRepository expenseRepository;
    private UserService userService;
    private UserExpenseService userExpenseService;
    private GroupExpenseService groupExpenseService;

    public Expense createExpense(CreateExpenseDto createExpenseDto) {

        List<User> users = userService.getUsers(createExpenseDto.getUserIds());

        Expense expense = Expense.builder()
                .description(createExpenseDto.getDescription())
                .amount(createExpenseDto.getAmount())
                .users(users)
                .expenseStatus(ExpenseStatus.PENDING)
                .build();

        return expenseRepository.save(expense);
    }

    public UserExpense createUserExpense(CreateUserExpenseDto createExpenseDto) {

        Expense expense = expenseRepository.findById(createExpenseDto.getExpenseId()).orElseThrow(
                () -> new ExpenseNotFoundException(createExpenseDto.getExpenseId())
        );

        User user = userService.getUser(createExpenseDto.getUserId());
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + createExpenseDto.getUserId());
        }

        UserExpense userExpense = UserExpense.builder()
                .expense(expense)
                .user(user)
                .expenseType(createExpenseDto.getType())
                .amount(createExpenseDto.getAmount())
                .build();

        return userExpenseService.createUserExpense(userExpense);

    }

    public GroupExpense createGroupExpense(CreateGroupExpenseDto createGroupExpenseDto) {
        return null;
    }
}
