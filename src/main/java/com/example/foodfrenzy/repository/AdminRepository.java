package com.example.foodfrenzy.repository;

import com.example.foodfrenzy.entity.Admin;
import org.springframework.data.repository.CrudRepository;


public interface AdminRepository extends CrudRepository<Admin, Integer>
{
    public Admin findByAdminEmail(String email);
}

