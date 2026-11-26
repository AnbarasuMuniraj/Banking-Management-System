package com.app.banking_management.service;

import com.app.banking_management.entity.User;
import com.app.banking_management.exception.UserNotFoundException;
import com.app.banking_management.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private UserRepository userRepo;

    public UserService(UserRepository userRepo) {

        this.userRepo = userRepo;
    }
    public User saveUser(User user){

        return userRepo.save(user);
    }

    public User findUser(Long id){
        User user=userRepo.findById(id).orElseThrow(()->new UserNotFoundException("user not found"));
        return user;
    }

    public List<User> findAll(){
        return userRepo.findAll();
    }

    public User updateUser(long id,User user){
        User existing_User=userRepo.findById(id).orElseThrow(()->new UserNotFoundException("user is not found"));
        existing_User.setEmail(user.getEmail());
        existing_User.setUsername(user.getUsername());
        existing_User.setPhone(user.getPhone());
        return userRepo.save(existing_User);

    }

    public String deleteUser(long id){
        User user=userRepo.findById(id).orElseThrow(()->new UserNotFoundException("user not found "));
         userRepo.delete(user);
         return "user has been deleted";
    }
}
