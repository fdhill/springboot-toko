package com.example.demo_api.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_api.dto.CategoryDTO;
import com.example.demo_api.dto.ResponData;
import com.example.demo_api.model.Category;
import com.example.demo_api.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping
    public Iterable findAll() {
        return categoryService.findAll();
    }

    @GetMapping("/{id}")
    public Category findById(@PathVariable("id") Long id) {
        return categoryService.findById(id);
    }

    @PostMapping
    public ResponseEntity<ResponData<Category>> create(@Valid @RequestBody CategoryDTO categoryDTO, Errors errors) {
        ResponData<Category> responseData = new ResponData<>();

        if (errors.hasErrors()) {
            for (ObjectError error : errors.getAllErrors()) {
                responseData.getMessage().add(error.getDefaultMessage());
            }
            responseData.setStatus(false);
            responseData.setPayload(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseData);
        }

        Category category = modelMapper.map(categoryDTO, Category.class);

        responseData.setStatus(true);
        responseData.setPayload(categoryService.save(category));
        return ResponseEntity.ok(responseData);
    }

    @PutMapping
    public ResponseEntity<ResponData<Category>> update(@Valid @RequestBody Category category, Errors error) {
        ResponData<Category> respon = new ResponData<>();
        if (error.hasErrors()) {
            for (ObjectError erro : error.getAllErrors()) {
                respon.getMessage().add(erro.getDefaultMessage());
            }
            respon.setStatus(false);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respon);
        }
        respon.setStatus(true);
        respon.setPayload(categoryService.save(category));
        return ResponseEntity.ok(respon);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable("id") Long id) {
        categoryService.deletById(id);
    }

    /*===================="Pembatas dari CRUD"====================*/
}
