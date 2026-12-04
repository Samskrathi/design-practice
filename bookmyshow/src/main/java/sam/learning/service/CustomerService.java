package sam.learning.service;


import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import sam.learning.dto.CustomerRequest;
import sam.learning.exception.CustomerNotFoundException;
import sam.learning.exception.EmailAlreadyPresentException;
import sam.learning.model.Customer;
import sam.learning.model.User;
import sam.learning.repository.CustomerRepository;

import java.util.Optional;

@Service
@AllArgsConstructor
public class CustomerService {

    private CustomerRepository customerRepository;
    private UserService userService;

    public Customer getCustomer(Long id) {
        return customerRepository
                .findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public Customer getCustomerInternal(Long id) {
        return customerRepository
                .findById(id)
                .orElse(null);
    }

    public Customer createCustomer(CustomerRequest customerRequest) {
        //validate if email unique
        Optional<Customer> existingCustomer = customerRepository.findCustomerByEmail(customerRequest.getEmail());
        if(existingCustomer.isPresent()) {
            throw new EmailAlreadyPresentException();
        }

        //create the user
        User user = userService.createUser(customerRequest.getUserName(), customerRequest.getPassword());

        Customer customer = Customer.builder()
                .fullName(customerRequest.getFullName())
                .email(customerRequest.getEmail())
                .city(customerRequest.getCity())
                .phoneNumber(customerRequest.getPhoneNumber())
                .user(user)
                .build();

        //create the customer
        return customerRepository.save(customer);
    }
}
