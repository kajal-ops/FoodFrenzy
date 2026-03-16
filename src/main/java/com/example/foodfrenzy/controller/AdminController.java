package com.example.foodfrenzy.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.foodfrenzy.count.Logic;
import com.example.foodfrenzy.entity.*;
import com.example.foodfrenzy.loginCredentials.*;
import com.example.foodfrenzy.services.*;

@Controller
public class AdminController {

    @Autowired
    private UserServices services;

    @Autowired
    private AdminServices adminServices;

    @Autowired
    private ProductServices productServices;

    @Autowired
    private OrderServices orderServices;

    private String email;
    private User user;

    // ---------------- LOGIN PAGES ----------------

    @GetMapping("/admin/login")
    public String adminLoginPage() {
        return "Login";
    }

    @GetMapping("/user/login")
    public String userLoginPage() {
        return "User_Login";
    }

    @GetMapping("/admin/register")
    public String adminRegisterPage() {
        return "Admin_Register";
    }

    @GetMapping("/user/register")
    public String userRegisterPage() {
        return "User_Register";
    }

    // ---------------- LOGIN HANDLERS ----------------

    @PostMapping("/adminLogin")
    public String getAllData(@ModelAttribute("adminLogin") AdminLogin login, Model model) {

        String email = login.getEmail();
        String password = login.getPassword();

        if (adminServices.validateAdminCredentials(email, password)) {
            return "redirect:/admin/services";
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "Login";
        }
    }

    @PostMapping("/userLogin")
    public String userLogin(@ModelAttribute("userLogin") UserLogin login, Model model) {

        email = login.getUserEmail();
        String password = login.getUserPassword();

        if (services.validateLoginCredentials(email, password)) {

            user = this.services.getUserByEmail(email);
            List<Orders> orders = this.orderServices.getOrdersForUser(user);

            model.addAttribute("orders", orders);
            model.addAttribute("name", user.getUname());

            return "BuyProduct";
        } else {
            model.addAttribute("error2", "Invalid email or password");
            return "Login";
        }
    }

    // ---------------- ADMIN DASHBOARD ----------------

    @GetMapping("/admin/services")
    public String returnBack(Model model) {

        List<User> users = this.services.getAllUser();
        List<Admin> admins = this.adminServices.getAll();
        List<Product> products = this.productServices.getAllProducts();
        List<Orders> orders = this.orderServices.getOrders();

        model.addAttribute("users", users);
        model.addAttribute("admins", admins);
        model.addAttribute("products", products);
        model.addAttribute("orders", orders);

        return "Admin_Page";
    }

    // ---------------- ADMIN ----------------

    @GetMapping("/addAdmin")
    public String addAdminPage() {
        return "Add_Admin";
    }

    @PostMapping("/addingAdmin")
    public String addAdmin(@ModelAttribute Admin admin) {

        this.adminServices.addAdmin(admin);
        return "redirect:/admin/services";
    }

    @GetMapping("/updateAdmin/{adminId}")
    public String update(@PathVariable("adminId") int id, Model model) {

        Admin admin = this.adminServices.getAdmin(id);
        model.addAttribute("admin", admin);

        return "Update_Admin";
    }

    @GetMapping("/updatingAdmin/{id}")
    public String updateAdmin(@ModelAttribute Admin admin, @PathVariable("id") int id) {

        this.adminServices.update(admin, id);
        return "redirect:/admin/services";
    }

    @GetMapping("/deleteAdmin/{id}")
    public String deleteAdmin(@PathVariable("id") int id) {

        this.adminServices.delete(id);
        return "redirect:/admin/services";
    }

    // ---------------- PRODUCT ----------------

    @GetMapping("/addProduct")
    public String addProduct() {
        return "Add_Product";
    }

    @GetMapping("/updateProduct/{productId}")
    public String updateProduct(@PathVariable("productId") int id, Model model) {

        Product product = this.productServices.getProduct(id);
        model.addAttribute("product", product);

        return "Update_Product";
    }

    // ---------------- USER ----------------

    @GetMapping("/addUser")
    public String addUser() {
        return "Add_User";
    }

    @GetMapping("/updateUser/{userId}")
    public String updateUserPage(@PathVariable("userId") int id, Model model) {

        User user = this.services.getUser(id);
        model.addAttribute("user", user);

        return "Update_User";
    }

    // ---------------- ORDER ----------------

    @PostMapping("/product/order")
    public String orderHandler(@ModelAttribute Orders order, Model model) {

        double totalAmount = Logic.countTotal(order.getoPrice(), order.getoQuantity());

        order.setTotalAmmout(totalAmount);
        order.setUser(user);
        order.setOrderDate(new Date());

        this.orderServices.saveOrder(order);

        model.addAttribute("amount", totalAmount);

        return "Order_success";
    }

    @GetMapping("/product/back")
    public String back(Model model) {

        List<Orders> orders = this.orderServices.getOrdersForUser(user);
        model.addAttribute("orders", orders);

        return "BuyProduct";
    }

    // ---------------- SEARCH ----------------

    @PostMapping("/product/search")
    public String seachHandler(@RequestParam("productName") String name, Model model) {

        Product product = this.productServices.getProductByName(name);

        List<Orders> orders = this.orderServices.getOrdersForUser(user);
        model.addAttribute("orders", orders);

        if (product == null) {
            model.addAttribute("message", "SORRY...! Product Unavailable");
            return "BuyProduct";
        }

        model.addAttribute("product", product);
        return "BuyProduct";
    }
}
