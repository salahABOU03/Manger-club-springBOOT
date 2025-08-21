package com.surfclub.controllers;

import com.surfclub.entities.User;
import com.surfclub.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
//@CrossOrigin(origins = "http://localhost:4200") // Angular/Flutter web autorisé

@CrossOrigin(origins = "*")

public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ✅ GET all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.findAll();
    }

    // ✅ GET user by ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        Optional<User> user = userService.findById(id);
        return user.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    // ✅ POST new user
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.save(user);
    }

    // ✅ PUT update user
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updatedUser) {
        return userService.findById(id)
                .map(user -> {
                    user.setUsername(updatedUser.getUsername());
                    user.setPassword(updatedUser.getPassword());
                    user.setRole(updatedUser.getRole());
                    return ResponseEntity.ok(userService.save(user));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ DELETE user
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        return userService.findById(id)
                .map(user -> {
                    userService.delete(user);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

@PostMapping("/login")
public ResponseEntity<User> login(@RequestBody User loginRequest) {
    User user = userService.findByUsername(loginRequest.getUsername());

    if (user != null && user.getPassword().equals(loginRequest.getPassword())) {
        return ResponseEntity.ok(user); // retourne l'objet User complet
    }

    return ResponseEntity.status(401).build(); // Unauthorized
}
}
