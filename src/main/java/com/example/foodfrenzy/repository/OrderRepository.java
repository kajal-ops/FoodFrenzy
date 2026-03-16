package com.example.foodfrenzy.repository;



import java.util.List;

import com.example.foodfrenzy.entity.Orders;
import com.example.foodfrenzy.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;



public interface OrderRepository extends JpaRepository<Orders, Integer>
{
    List<Orders> findOrdersByUser(User user);
}

