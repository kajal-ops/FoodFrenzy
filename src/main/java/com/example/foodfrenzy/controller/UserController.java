package com.example.foodfrenzy.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.foodfrenzy.entity.User;
import com.example.foodfrenzy.services.UserServices;

@Controller
public class UserController
{
    @Autowired
    private UserServices services;

    @PostMapping("/addingUser")
    public String  addUser(@ModelAttribute User user)
    {
        System.out.println(user);
        this.services.addUser(user);
        return "redirect:/admin/services";
    }

    @GetMapping("/updatingUser/{id}")
    public String updateUser(@ModelAttribute User user, @PathVariable("id") int id)
    {
        this.services.updateUser(user, id);
        return "redirect:/admin/services";
    }

    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable("id" )int id)
    {
        this.services.deleteUser(id);
        return "redirect:/admin/services";
    }



}
