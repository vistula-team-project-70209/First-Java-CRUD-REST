package com.asimbal.first_java_crud;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repository;

    public CustomerController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Customer> getCustomers(
            @RequestParam(required = false) String name) {

        if (name != null && !name.isBlank()) {
            return repository.findByNameContainingIgnoreCase(name);
        }

        return repository.findAll();
    }

    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        return Map.of(
                "totalCustomers", repository.count(),
                "contributorStudentId", "78453"
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Customer> addCustomer(
            @RequestBody Customer customer) {

        if (!isValid(customer)) {
            return ResponseEntity.badRequest().build();
        }

        Customer saved = repository.save(
                new Customer(customer.getName(), customer.getEmail()));

        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Long id,
            @RequestBody Customer details) {

        if (!isValid(details)) {
            return ResponseEntity.badRequest().build();
        }

        return repository.findById(id)
                .map(customer -> {
                    customer.setName(details.getName());
                    customer.setEmail(details.getEmail());
                    return ResponseEntity.ok(repository.save(customer));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean isValid(Customer customer) {
        return customer != null
                && customer.getName() != null
                && !customer.getName().isBlank()
                && customer.getEmail() != null
                && !customer.getEmail().isBlank()
                && customer.getEmail().contains("@");
    }
}
