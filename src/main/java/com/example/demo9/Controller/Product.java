
package com.example.demo9.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class Product {
    @GetMapping("/product")
    public String getAllProducts() {
        return "Display all products";
    }
    @GetMapping("/product/{id}")
    public String getProduct(@PathVariable int id) {
        return "product id:"+id;
    }
    @PostMapping("/product")
    public String addProduct(@RequestBody String product) {
        return "Product added:"+product;
    }
    @PutMapping("/product/{id}")
    public String updateProduct(@PathVariable int id, @RequestBody String product) {
        return "product id"+id+"updated product"+product;
    }
    @DeleteMapping("/product/{id}")
    public String deleteProduct(@PathVariable int id) {
        return "product id"+id;
    }
}