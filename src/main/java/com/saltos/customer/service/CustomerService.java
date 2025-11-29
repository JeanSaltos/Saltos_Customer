package com.saltos.customer.service;

import com.saltos.customer.model.Customer;
import com.saltos.customer.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository repository;

    public List<Customer> findAll() { return repository.findAll(); }
    public Optional<Customer> findById(Long id) { return repository.findById(id); }
    public Customer save(Customer customer) { return repository.save(customer); }
    public void deleteById(Long id) { repository.deleteById(id); }

    public Customer update(Long id, Customer customerDetails) {
        return repository.findById(id).map(customer -> {
            customer.setFirstName(customerDetails.getFirstName());
            customer.setLastName(customerDetails.getLastName());
            customer.setEmail(customerDetails.getEmail());
            customer.setPhoneNumber(customerDetails.getPhoneNumber());
            customer.setStatus(customerDetails.getStatus());
            return repository.save(customer);
        }).orElse(null);
    }
}