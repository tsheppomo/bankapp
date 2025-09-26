package com.fnb.bankapp.controller;

import com.fnb.bankapp.model.Customer;
import com.fnb.bankapp.repository.CustomersRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")

public class CustomerController {
    private final CustomersRepository repo;
    public CustomerController(CustomersRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Customer> getAllCustomers(){
        return repo.findAll();
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer){
        return repo.save(customer);
    }


}
