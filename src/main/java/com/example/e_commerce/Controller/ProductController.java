package com.example.e_commerce.Controller;

import com.example.e_commerce.dtos.CreateProductRequestDto;
import com.example.e_commerce.dtos.GetProductResponseDto;
import com.example.e_commerce.dtos.GetProductWithDetailsResponseDto;
import com.example.e_commerce.schema.Product;
import com.example.e_commerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<GetProductResponseDto>> getAllProducts() {
        List<GetProductResponseDto> allProducts = productService.getAllProducts();
        return new ResponseEntity<>(allProducts, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetProductWithDetailsResponseDto> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);

        GetProductWithDetailsResponseDto response = GetProductWithDetailsResponseDto.builder()
                .title(product.getTitle())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .imageUrl(product.getImageUrl())
                .rating(product.getRating())
                .category(product.getCategory().getName())
                .build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody CreateProductRequestDto productRequest) {
        Product createdProduct = productService.createProduct(productRequest);
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> productsByCategory = productService.getProductsByCategory(category);
        return new ResponseEntity<>(productsByCategory, HttpStatus.OK);
    }

}
