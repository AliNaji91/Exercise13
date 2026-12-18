package com.example.exercise13_q2.Controller;


import com.example.exercise13_q2.API.ApiResponse;
import com.example.exercise13_q2.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/customers")
public class CustomersController {

    ArrayList<Customer> customers = new ArrayList<>();

    @GetMapping("/get-customers")
    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    @PostMapping("/add-customer")
    public ApiResponse addCustomer(@RequestBody Customer customer) {
        customers.add(customer);
        return new ApiResponse("Customer added successfully");
    }

    @PutMapping("/update-customer/{index}")
    public ApiResponse updateCustomer(@PathVariable int index, @RequestBody Customer customer) {
        customers.set(index, customer);
        return new ApiResponse("Customer updated successfully");
    }

    @DeleteMapping("/delete-customer/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index) {
        customers.remove(index);
        return new ApiResponse("Customer deleted successfully");
    }

    @PutMapping("/deposit/{index}/{amount}")
    public ApiResponse depositMoney(@PathVariable int index, @PathVariable double amount) {
        customers.get(index).setBalance(customers.get(index).getBalance() + amount);
        return new ApiResponse("Money deposited successfully");
    }

    @PutMapping("/withdraw/{index}/{amount}")
    public ApiResponse withdrawMoney(@PathVariable int index, @PathVariable double amount) {

        if (customers.get(index).getBalance() >= amount) {
            customers.get(index).setBalance(customers.get(index).getBalance() - amount);
            return new ApiResponse("Money withdrawn successfully");
        }

        return new ApiResponse("Insufficient balance");
    }

}