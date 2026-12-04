package sam.learning.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.repository.GroupExpenseRepository;

@Service
@AllArgsConstructor
public class GroupExpenseService {

    private GroupExpenseRepository groupExpenseRepository;
}
