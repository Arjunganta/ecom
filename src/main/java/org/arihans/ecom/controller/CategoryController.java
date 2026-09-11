package org.arihans.ecom.controller;

import org.arihans.ecom.model.Category;
import org.arihans.ecom.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    @GetMapping("/getCategories")
    public ResponseEntity<List<Category>> getCategories(){
       List<Category> categoryList = categoryService.getCategories();

      return ResponseEntity.status(HttpStatus.OK).body(categoryList);
    }

    @PostMapping("/addCategory")
    public ResponseEntity<String> addCategory(@RequestBody Category category){
        String response = categoryService.addCategory(category);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



}
