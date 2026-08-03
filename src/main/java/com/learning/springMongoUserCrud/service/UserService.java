package com.learning.springMongoUserCrud.service;

import com.learning.springMongoUserCrud.model.User;
import com.learning.springMongoUserCrud.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public User createUser(User user) {
        user.setCreatedAt(System.currentTimeMillis());
        user.setUpdatedAt(System.currentTimeMillis());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        try {
            emailService.sendWelcomeEmail(savedUser.getEmail(), savedUser.getName());
        } catch (RuntimeException exception) {
            log.warn("User {} was registered, but the welcome email could not be sent", savedUser.getEmail(), exception);
        }
        return savedUser;
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    
    public Optional<User> getUserById(String id) {
        return userRepository.findById(id);
    }
    
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public User updateUser(String id, User user) {
        Optional<User> existingUser = userRepository.findById(id);
        if (existingUser.isPresent()) {
            User userToUpdate = existingUser.get();
            if (user.getName() != null && !user.getName().isEmpty()) {
                userToUpdate.setName(user.getName());
            }
            if (user.getEmail() != null && !user.getEmail().isEmpty()) {
                userToUpdate.setEmail(user.getEmail());
            }
            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                userToUpdate.setPassword(passwordEncoder.encode(user.getPassword()));
            }
            if (user.getPhone() != null && !user.getPhone().isEmpty()) {
                userToUpdate.setPhone(user.getPhone());
            }
            if (user.getAddress() != null && !user.getAddress().isEmpty()) {
                userToUpdate.setAddress(user.getAddress());
            }
            userToUpdate.setUpdatedAt(System.currentTimeMillis());
            return userRepository.save(userToUpdate);
        }
        return null;
    }
    
    public boolean deleteUser(String id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
