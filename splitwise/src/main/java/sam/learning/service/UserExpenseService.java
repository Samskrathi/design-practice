package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.model.UserExpense;
import sam.learning.repository.UserExpenseRepository;

@Service
@AllArgsConstructor
public class UserExpenseService {

    private UserExpenseRepository userExpenseRepository;


    public UserExpense createUserExpense(UserExpense userExpense) {

        return userExpenseRepository.save(userExpense);
    }
}
