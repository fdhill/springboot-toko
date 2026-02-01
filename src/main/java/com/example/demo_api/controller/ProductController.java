package com.example.demo_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_api.dto.ResponData;
import com.example.demo_api.dto.SearchData;
import com.example.demo_api.model.Product;
import com.example.demo_api.model.Supplier;
import com.example.demo_api.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired //Otomatis menjadikana produc service(tidak perlu ProductService productService = new ProductService())
    ProductService productService;

    @GetMapping
    public List findAll() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable("id") Long id) {
        return productService.findById(id);
    }

    @PostMapping
    public ResponseEntity<ResponData<Product>> create(@Valid @RequestBody Product product, Errors errors) {
        ResponData<Product> responseData = new ResponData<>();

        if (errors.hasErrors()) {
            for (ObjectError error : errors.getAllErrors()) {
                responseData.getMessage().add(error.getDefaultMessage());
            }
            responseData.setStatus(false);
            responseData.setPayload(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseData);
        }

        responseData.setStatus(true);
        responseData.setPayload(productService.save(product));
        return ResponseEntity.ok(responseData);
    }

    @PutMapping
    public ResponseEntity<ResponData<Product>> update(@Valid @RequestBody Product product, Errors error) {
        ResponData<Product> respon = new ResponData<>();
        if (error.hasErrors()) {
            for (ObjectError erro : error.getAllErrors()) {
                respon.getMessage().add(erro.getDefaultMessage());
            }
            respon.setStatus(false);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respon);
        }
        respon.setStatus(true);
        respon.setPayload(productService.save(product));
        return ResponseEntity.ok(respon);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable("id") Long id) {
        productService.deletById(id);
    }

    @PostMapping("/{id}")
    public void addSupplier(@RequestBody Supplier supplier, @PathVariable("id") Long id){
        productService.addSuplier(supplier, id);
    }
    
    /*===================="Auto"====================*/

    @GetMapping("/category/{id}")
    public Iterable<Product> findByCategoryId(@PathVariable("id") Long id){
        return productService.findProductsByCategory(id);
    }

    @GetMapping("/search")
    public Iterable<Product> findByNameProduct(@RequestParam("name") String name) {
        return productService.findByNameContaining(name);
    }

    @GetMapping("/searchOne")
    public Product findByName(@RequestParam("name") String name) {
        return productService.findByName(name);
    }

    // @GetMapping("/search/supplier/{id}")
    // public Iterable<Product> findProductBySuppliersId(@PathVariable("id") Long id){
    //     return productService.findProductBySuppliersId(id);
    // }

    /*===================="Manual QUERY"====================*/

    @PostMapping("/search/name")
    public Product findOneProductByName(@RequestBody SearchData searchData){
        return productService.findOneProductByName(searchData.getSearchKey());
    }

    @PostMapping("/search/nameLike")
    public Iterable<Product> findOneProductByNameLike(@RequestBody SearchData searchData){
        return productService.findProductByName(searchData.getSearchKey());
    }

    @GetMapping("/search/supplier/{id}")
    public Iterable<Product> findBySupplierId(@PathVariable("id") Long id){
        return productService.findBySupplierId(id);
    }
    
}
