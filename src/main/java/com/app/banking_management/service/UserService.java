
package com.app.banking_management.service;

import com.app.banking_management.entity.User;
import com.app.banking_management.entity.Role;
import com.app.banking_management.exception.UserNotFoundException;
import com.app.banking_management.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.CUSTOMER);
        return userRepo.save(user);
    }

    public User findUser(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("user not found"));
    }

    public List<User> findAll() {
        return userRepo.findAll();
    }

    public User updateUser(long id, User user) {
        User existing_User = userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("user is not found"));

        existing_User.setEmail(user.getEmail());
        existing_User.setUsername(user.getUsername());
        existing_User.setPhone(user.getPhone());

        return userRepo.save(existing_User);
    }

    public String deleteUser(long id) {
        User user = userRepo.findById(id)
                .orElseThrow(() -> new UserNotFoundException("user not found"));

        userRepo.delete(user);
        return "user has been deleted";
    }

    public String resetPassword(String email, String newPassword) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("user not found"));

        user.setPassword(passwordEncoder.encode(newPassword));
        user.setRole(Role.CUSTOMER);

        userRepo.save(user);

        return "Password reset successfully";
    }
}
