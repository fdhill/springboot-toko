package com.example.demo_api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo_api.model.Product;
import com.example.demo_api.model.Supplier;
import com.example.demo_api.repository.ProductRepo;

import jakarta.transaction.Transactional;

// fungsinya: seperti try catch. jadi ketika proses berjalan dan langkah ke 3
// nya salah maka langkah 1,2 nya akan di batalkan (semisal langkah 1,2
// menambahkan data ke db maka datanya tidak akan jadi di tambahkan ke db)
@Service
@Transactional
public class ProductService {

    @Autowired
    private ProductRepo repository;

    @Autowired
    private SupplierService supplierService;

    public List<Product> findAll() {
        return (List<Product>) repository.findAll();
    }

    public Product findById(Long id) {
        Optional<Product> temp = repository.findById(id);
        if (!temp.isPresent()) {
            return null;
        }
        return temp.get();
        // Optional fungsinya: seperti container agar aman. contohnya kita menggunakan
        // object nya secara langsung dan ketika kita mencoba mengakses objectnya secara
        // langsung dia akan error jika objectnya bernilai null.
        // Dengan optional ini seolah2 kita harus mengecek dulu apakah di dalam
        // container kita ini memiliki isi atau tidak
    }

    public Product save(Product product) {
        return repository.save(product);
    }

    public void deletById(Long id) {
        repository.deleteById(id);
    }

    /* ==============<>============== */

    public void addSuplier(Supplier supplier, Long id) {
        Product product = findById(id);

        if (product == null) {
            throw new RuntimeException("Product with ID : " + id + " not found");
        }

        product.getSuppliers().add(supplier);
        save(product);
    }

    /*===================="Auto"====================*/

    public Iterable<Product> findProductsByCategory(Long categoryId) {
        return repository.findByCategoryId(categoryId);
    }

    public Iterable<Product> findByNameContaining(String name){
        return repository.findByNameContaining(name);
    }

    public Product findByName(String name){
        return repository.findByName(name);
    }

    public Iterable<Product> findProductBySuppliersId(Long id){
        return repository.findProductBySuppliersId(id);
    }

    /*===================="Manual QUERY"====================*/

    public Product findOneProductByName(String name){
        return repository.findProductByName(name);
    }

    public Iterable<Product> findProductByName(String name){
        return repository.findByNameLike("%" + name + "%");
    }

    public Iterable<Product> findBySupplierId(Long id){
        Supplier supplier = supplierService.findById(id);
        if(supplier == null){
            return new ArrayList<>();
        }
        return repository.findBySupplier(supplier);
    }

}
