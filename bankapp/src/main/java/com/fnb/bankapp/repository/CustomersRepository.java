package com.fnb.bankapp.repository;

import com.fnb.bankapp.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomersRepository extends JpaRepository<Customer, Long> {
    //Get all CRUD methods for database
}
