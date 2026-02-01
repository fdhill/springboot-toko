package com.example.demo_api.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.demo_api.model.Supplier;

public interface SupplierRepo extends CrudRepository<Supplier, Long>{

}
