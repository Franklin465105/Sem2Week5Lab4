package ie.atu.sem2lab4.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Customer {
    private Long id;

    @NotBlank(message = "Customer name is required")
    private String name;

    @Positive(message = "Email Must be valid.")
    @NotBlank(message = "Email is required")
    private double email;
}




