package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.vinoth.vehicle_service_management.Customer;

import service.CustomerService;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Save Customer
    @PostMapping
    public Customer saveCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }

    // Get All Customers
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // Get Customer By Id
    @GetMapping("/{cid}")
    public Customer getCustomerById(@PathVariable int cid) {
        return customerService.getCustomerById(cid);
    }

    // Update Customer
    @PutMapping
    public Customer updateCustomer(@RequestBody Customer customer) {
        return customerService.updateCustomer(customer);
    }

    // Delete Customer
    @DeleteMapping("/{cid}")
    public String deleteCustomer(@PathVariable int cid) {
        return customerService.deleteCustomer(cid);
    }
}