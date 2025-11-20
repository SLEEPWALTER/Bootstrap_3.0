package com.dima.kata.controllers;

import com.dima.kata.models.Role;
import com.dima.kata.models.User;
import com.dima.kata.repository.RoleRepository;
import com.dima.kata.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/users")
public class UserRestController {

    @Autowired
    private UserService userService;

    @Autowired
    private RoleRepository roleRepository;

    // Получить всех пользователей
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Получить пользователя по ID (через параметр запроса)
    @GetMapping("/get")
    public User getUserById(@RequestParam Long id) {
        return userService.getUserById(id);
    }

    // Создать пользователя
    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        // Устанавливаем роль USER по умолчанию
        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Role USER not found"));
        user.setRoles(Set.of(userRole));

        return userService.saveUser(user);
    }

    // Обновить пользователя (через параметр запроса)
    @PutMapping("/update")
    public User updateUser(@RequestParam Long id, @RequestBody User user) {
        user.setId(id);
        return userService.saveUser(user);
    }

    // Удалить пользователя (через параметр запроса)
    @DeleteMapping("/delete")
    public void deleteUser(@RequestParam Long id) {
        userService.deleteUserById(id);
    }

    // Получить все роли
    @GetMapping("/roles")
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}