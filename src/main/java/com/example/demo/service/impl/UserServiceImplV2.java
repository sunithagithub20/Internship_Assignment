package com.example.demo.service.impl;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import com.example.demo.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service("userServiceV2")
public class UserServiceImplV2 implements UserService {

    private final UserRepository repo;

    public UserServiceImplV2(UserRepository repo) {
        this.repo = repo;
    }

    // ✅ CREATE — V2 logic (name uppercase)
    @Override
    public User createUser(User user) {
        user.setName(user.getName().toUpperCase());
        return repo.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));
    }

    @Override
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // ❌ PUT — NOT ALLOWED IN V2
    @Override
    public User updateUser(Long id, User user) {
        throw new UnsupportedOperationException("PUT not supported in V2. Use PATCH.");
    }

    // ✅ PATCH — PARTIAL UPDATE (V2 SPECIAL FEATURE)
    @Override
    public User patchUser(Long id, User user) {

        User existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + id));

        if (user.getName() != null && !user.getName().isBlank()) {
            existing.setName(user.getName().toUpperCase());
        }

        if (user.getEmail() != null && !user.getEmail().isBlank()) {
            existing.setEmail(user.getEmail());
        }

        return repo.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        repo.deleteById(id);
    }

    @Override
    public void deleteUsers(List<Long> ids) {
        repo.deleteAllById(ids);
    }
}
