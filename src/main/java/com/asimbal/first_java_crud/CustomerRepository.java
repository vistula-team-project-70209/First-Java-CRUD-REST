package com.asimbal.first_java_crud;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    List<Customer> findByNameContainingIgnoreCase(String name);
}
