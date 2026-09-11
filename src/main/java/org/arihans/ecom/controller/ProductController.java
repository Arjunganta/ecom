package org.arihans.ecom.controller;

import org.arihans.ecom.model.Product;
import org.arihans.ecom.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/getProduct")
    public ResponseEntity<Product> getProduct(@RequestParam(name="id") Long id){
         Product product = productService.getProduct(id);
         return ResponseEntity.ok(product);
    }

    @PostMapping("/addProduct")
    public ResponseEntity<String> addProduct(@RequestBody @Validated Product product){
        String response = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/getProducts")
    public ResponseEntity<List<Product>> getProducts(){
        List<Product>  products = productService.getProducts();
       return ResponseEntity.status(HttpStatus.OK).body(products);
    }


}
