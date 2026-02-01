package com.example.demo_api.repository;

import com.example.demo_api.model.*;

import jakarta.websocket.server.PathParam;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface ProductRepo extends CrudRepository<Product, Long> {

    Iterable<Product> findByCategoryId(Long categoryId);

    public Iterable<Product> findByNameContaining(String name);

    public Product findByName(String name);

    public Iterable<Product> findProductBySuppliersId(Long id);

    /*Manual QUERY */

    @Query("Select p From Product p WHERE p.name = :name")
    public Product findProductByName(@PathParam("name") String name);

    @Query("SELECT p FROM Product p WHERE p.name Like :name")
    public Iterable<Product> findByNameLike(@PathParam("name") String name);

    @Query("SELECT p FROM Product p WHERE :supplier MEMBER OF p.suppliers")
    public Iterable<Product> findBySupplier(@PathParam("supplier") Supplier supplier);

}