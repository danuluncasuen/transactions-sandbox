package com.danuluncasu.transactions.client;

import com.danuluncasu.transactions.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserApi {

    private final UserService userService;

    public UserApi(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/")
    ResponseEntity<?> createUser(@RequestBody String name) {
        userService.createUser(name);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody String newName) {
        userService.updateUser(id, newName);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/")
    ResponseEntity<? extends List> getAll() {
        return ResponseEntity.ok(userService.getUsers());
    }
}
