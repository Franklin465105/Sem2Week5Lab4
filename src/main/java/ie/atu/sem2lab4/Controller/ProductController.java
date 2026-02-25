package ie.atu.sem2lab4.Controller;


import ie.atu.sem2lab4.Model.Product;
import ie.atu.sem2lab4.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController


@RequestMapping("/Products")
public class ProductController {
    private final ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping("/addProduct")
    public ResponseEntity<Product> addProduct(@Valid @RequestBody Product product)
    {
        Product saved = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    @GetMapping("/allProducts")

    public ResponseEntity<List<Product>> getProducts()
    {
        return ResponseEntity.ok(productService.getAllProducts());
    }
}
