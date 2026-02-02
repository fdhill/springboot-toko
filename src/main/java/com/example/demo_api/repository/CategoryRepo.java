package com.example.demo_api.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

import com.example.demo_api.model.Category;

public interface CategoryRepo extends PagingAndSortingRepository<Category, Long>, CrudRepository<Category, Long>{

    Page<Category> findByNameContains(String name, Pageable pageable);

}
