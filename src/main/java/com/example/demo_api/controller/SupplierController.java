package com.example.demo_api.controller;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_api.dto.ResponData;
import com.example.demo_api.dto.SupplierDTO;
import com.example.demo_api.model.Supplier;
import com.example.demo_api.service.SupplierService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping
    public Iterable<Supplier> findAll(){
        return supplierService.findAll();
    }

    @GetMapping("/{id}")
    public Supplier findById(@PathVariable("id") Long id){
        return supplierService.findById(id);
    }

    @PostMapping()
    public ResponseEntity<ResponData<Supplier>> create(@Valid @RequestBody SupplierDTO supplierDTO, Errors errors) {

        ResponData<Supplier> responData = new ResponData<>();

        if (errors.hasErrors()) {
            for (ObjectError error : errors.getAllErrors()) {
                responData.getMessage().add(error.getDefaultMessage());
            }
            responData.setStatus(false);
            responData.setPayload(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responData);
        }

        /* kalau manual
        Supplier supplier = new Supplier();
        supplier.setName(supplierDTO.getName());
        supplier.setAddress(supplierDTO.getAddress());
        supplier.setEmail(supplierDTO.getEmail());
        */

        Supplier supplier = modelMapper.map(supplierDTO, Supplier.class); // Menggunakan mapper jadi otomatis yang samaa akan di masukkan ke dalam supplier

        responData.setStatus(true);
        responData.setPayload(supplierService.save(supplier));
        return ResponseEntity.ok(responData);
    }

    @PutMapping
    public ResponseEntity<ResponData<Supplier>> update(@Valid @RequestBody Supplier supplier, Errors errors){


        ResponData<Supplier> responData = new ResponData<>();

        if (errors.hasErrors()) {
            for (ObjectError error : errors.getAllErrors()) {
                responData.getMessage().add(error.getDefaultMessage());
            }
            responData.setStatus(false);
            responData.setPayload(null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responData);
        }

        responData.setStatus(true);
        responData.setPayload(supplierService.save(supplier));
        return ResponseEntity.ok(responData);
    }

    @DeleteMapping("/{id}")
    public void remove(@PathVariable("id") Long id){
        supplierService.deletById(id);
    }

    /*===================="Pembatas dari CRUD"====================*/

}
