package com.example.demo_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo_api.model.Supplier;
import com.example.demo_api.repository.SupplierRepo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class SupplierService {

    @Autowired
    SupplierRepo repository;

    public Supplier findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Iterable<Supplier> findAll() {
        return repository.findAll();
    }

    public Supplier save(Supplier supplier) {
        return repository.save(supplier);
    }

    public void deletById(Long id) {
        repository.deleteById(id);
    }
}
