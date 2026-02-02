package com.example.demo_api.service;

import com.example.demo_api.model.Category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo_api.repository.CategoryRepo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CategoryService {

    @Autowired
    private CategoryRepo repository;

    public Category findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Iterable<Category> findAll() {
        return repository.findAll();
    }

    public Category save(Category category) {
        return repository.save(category);
    }

    public void deletById(Long id) {
        repository.deleteById(id);
    }

    public Iterable<Category> findByName(String name, Pageable pageable){
        return repository.findByNameContains(name, pageable);
    }

    public Iterable<Category> saveAll(Iterable<Category> category){
        return repository.saveAll(category);
    }

}
