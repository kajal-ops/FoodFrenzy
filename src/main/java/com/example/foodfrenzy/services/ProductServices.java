package com.example.foodfrenzy.services;


import java.util.List;
import java.util.Optional;

import com.example.foodfrenzy.entity.Product;
import com.example.foodfrenzy.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductServices
{
    @Autowired
    private ProductRepository productRepository;

    public void addProduct(Product p)
    {
        this.productRepository.save(p);
    }

    public List<Product> getAllProducts()
    {
        List<Product> products=(List<Product>)this.productRepository.findAll();
        return products;
    }

    public Product getProduct(int id)
    {
        Optional<Product> optional = this.productRepository.findById(id);
        Product product=optional.get();
        return product;
    }

    public void updateproduct(Product p,int id)
    {
        p.setPid(id);
        Optional<Product> optional = this.productRepository.findById(id);
        Product prod=optional.get();

        if(prod.getPid()==id)
        {
            this.productRepository.save(p);
        }
    }
    public void deleteProduct(int id)
    {
        this.productRepository.deleteById(id);
    }

    public Product getProductByName(String name)
    {

        Product product= this.productRepository.findByPname(name);
        if(product!=null)
        {
            return product;
        }
        return null;

    }
}
