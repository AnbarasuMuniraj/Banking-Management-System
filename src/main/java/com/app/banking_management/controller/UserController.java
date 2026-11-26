package com.app.banking_management.controller;

import com.app.banking_management.entity.User;
import com.app.banking_management.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/saveUser")
    public User saveUser(@RequestBody User user){
        return userService.saveUser(user);
    }
    @GetMapping("/findbyid/{id}")
    public User finbyId(@PathVariable  Long id){
        return userService.findUser(id);
    }
    @GetMapping("/findAllUser")
    public List<User> findAll(){
        return userService.findAll();
    }
    @PutMapping("updateUser/{id}")
    public User updat_User(@PathVariable long id,@RequestBody  User user){
        return userService.updateUser(id,user);
    }
    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable  long id){
        return userService.deleteUser(id);
    }
}
