package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List; // ✅ REQUIRED IMPORT

@RestController
@RequestMapping("/api/v2/users")
public class UserControllerV2 {

    private final UserService service;

    public UserControllerV2(@Qualifier("userServiceV2") UserService service){
        this.service = service;
    }

    // GET all users
    @GetMapping
    public List<User> getAll() {
        return service.getAllUsers();
    }

    // POST — create user (with validation)
    @PostMapping
    public User create(@Valid @RequestBody User user){
        return service.createUser(user);
    }

    // PATCH — partial update (V2 speciality)
    @PatchMapping("/{id}")
    public User patchUser(@PathVariable Long id,
                          @RequestBody User user) {
        return service.patchUser(id, user);
    }
}
