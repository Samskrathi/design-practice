package sam.learning.strategies;

import sam.learning.dto.SettleUpTransaction;
import sam.learning.model.Expense;

import java.util.List;

public interface SettlementStrategy {
    List<SettleUpTransaction> settleExpenses(List<Expense> expenses);

}
