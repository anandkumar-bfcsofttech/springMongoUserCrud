package com.learning.springMongoUserCrud.controller;

import com.learning.springMongoUserCrud.model.User;
import com.learning.springMongoUserCrud.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/users")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public String listUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "user/list";
    }
    
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("user", new User());
        return "user/create";
    }
    
    @PostMapping("/create")
    public String createUser(@Valid @ModelAttribute User user, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "user/create";
        }
        
        if (userService.getUserByEmail(user.getEmail()).isPresent()) {
            model.addAttribute("error", "Email already exists!");
            return "user/create";
        }
        
        userService.createUser(user);
        return "redirect:/users";
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable String id, Model model) {
        Optional<User> user = userService.getUserById(id);
        if (user.isPresent()) {
            model.addAttribute("user", user.get());
            return "user/edit";
        }
        return "redirect:/users";
    }
    
    @PostMapping("/edit/{id}")
    public String updateUser(@PathVariable String id, @Valid @ModelAttribute User user, 
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("user", user);
            return "user/edit";
        }
        
        Optional<User> existingUser = userService.getUserById(id);
        if (existingUser.isPresent()) {
            User existingEmail = userService.getUserByEmail(user.getEmail()).orElse(null);
            if (existingEmail != null && !existingEmail.getId().equals(id)) {
                model.addAttribute("error", "Email already exists!");
                model.addAttribute("user", user);
                return "user/edit";
            }
            
            userService.updateUser(id, user);
            return "redirect:/users";
        }
        return "redirect:/users";
    }
    
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable String id) {
        userService.deleteUser(id);
        return "redirect:/users";
    }
    
    @GetMapping("/view/{id}")
    public String viewUser(@PathVariable String id, Model model) {
        Optional<User> user = userService.getUserById(id);
        if (user.isPresent()) {
            model.addAttribute("user", user.get());
            return "user/view";
        }
        return "redirect:/users";
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal UserDetails authenticatedUser, Model model) {
        return userService.getUserByEmail(authenticatedUser.getUsername())
                .map(user -> {
                    model.addAttribute("user", user);
                    return "user/profile";
                })
                .orElse("redirect:/login?error");
    }
}
