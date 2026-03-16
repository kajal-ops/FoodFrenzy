package com.example.foodfrenzy.repository;




import com.example.foodfrenzy.entity.User;
import org.springframework.data.repository.CrudRepository;



public interface UserRepository extends CrudRepository<User,Integer>
{
    public User findUserByUemail(String email);
}
