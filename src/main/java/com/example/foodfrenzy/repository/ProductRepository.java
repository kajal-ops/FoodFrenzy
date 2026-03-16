package com.example.foodfrenzy.repository;


import com.example.foodfrenzy.entity.Product;
import org.springframework.data.repository.CrudRepository;


public interface ProductRepository extends CrudRepository<Product,Integer>
{
    public Product findByPname(String name);

}

