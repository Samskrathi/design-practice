package sam.learning.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sam.learning.dto.CustomerRequest;
import sam.learning.exception.InvalidCustomerException;
import sam.learning.model.Customer;
import sam.learning.service.CustomerService;

@RestController
@RequestMapping("/customer")
@AllArgsConstructor
public class CustomerController {

    private CustomerService customerService;

    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable Long id) {

        return customerService.getCustomer(id);

    }

    @PostMapping
    public Customer createCustomer(@RequestBody CustomerRequest customerRequest) {
        validate(customerRequest);
        return customerService.createCustomer(customerRequest);

    }

    private void validate(CustomerRequest customerRequest) {
        if(customerRequest.getEmail() == null || customerRequest.getEmail().isBlank()) {
            throw new InvalidCustomerException();
        }
    }



}

//task create and get api for movies, show and seat
