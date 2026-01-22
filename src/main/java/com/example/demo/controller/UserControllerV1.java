package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserControllerV1 {

    private final UserService service;

    public UserControllerV1(@Qualifier("userServiceV1") UserService service){
        this.service = service;
    }

    // ✅ CREATE
    @PostMapping
    public User create(@Valid @RequestBody User user){
        return service.createUser(user);
    }

    // ✅ GET BY ID
    @GetMapping("/{id}")
    public User get(@PathVariable Long id){
        return service.getUserById(id);
    }

    // ✅ GET ALL
    @GetMapping
    public List<User> getAll(){
        return service.getAllUsers();
    }

    // ✅ PUT (full update)
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id,
                           @Valid @RequestBody User user) {
        return service.updateUser(id, user);
    }

    // ✅ DELETE SINGLE
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
        return "User deleted successfully with id " + id;
    }

    // ✅ DELETE MULTIPLE
    @DeleteMapping
    public String deleteMultipleUsers(@RequestBody List<Long> ids) {
        service.deleteUsers(ids);
        return "Users deleted successfully";
    }
}
