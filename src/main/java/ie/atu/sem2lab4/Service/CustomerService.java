package ie.atu.sem2lab4.Service;

import ie.atu.sem2lab4.Model.Customer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {
    private final List<Customer> customers = new ArrayList<>();
    private long nextId = 1;
    public Customer addCustomer(Customer customer) {
        customer.setId(nextId++);
        customers.add(customer);
        return customer;
    }
    public List<Customer> getAllCustomers() {
        return customers;
    }
}

