package ie.atu.sem2lab4.Controller;


import ie.atu.sem2lab4.Model.Customer;
import ie.atu.sem2lab4.Service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController


@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    @PostMapping("/addCustomer")
    public ResponseEntity<Customer> addCustomer(@Valid @RequestBody Customer customer)
    {
        Customer saved = customerService.addCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    @GetMapping("/allCustomers")

    public ResponseEntity<List<Customer>> getCustomers()
    {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }
}
