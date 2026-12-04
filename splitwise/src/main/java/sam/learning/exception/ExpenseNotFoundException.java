package sam.learning.exception;

public class ExpenseNotFoundException extends RuntimeException {

    public ExpenseNotFoundException(Long expenseId) {
        super("Expense not found for id: " + expenseId);
    }
}
