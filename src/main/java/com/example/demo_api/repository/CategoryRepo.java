package com.example.demo_api.repository;

import org.springframework.data.repository.CrudRepository;

import com.example.demo_api.model.Category;

public interface CategoryRepo extends CrudRepository<Category, Long> {

}
