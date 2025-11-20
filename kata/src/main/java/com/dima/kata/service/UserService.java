package com.dima.kata.service;

import com.dima.kata.models.User;
import com.dima.kata.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public User saveUser(User user) {
        // Обработка пароля
        if (user.getId() == null) {
            // Новый пользователь
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        } else {
            // Редактирование
            User existingUser = getUserById(user.getId());
            if (user.getPassword() == null || user.getPassword().isEmpty()) {
                user.setPassword(existingUser.getPassword());
            } else {
                user.setPassword(passwordEncoder.encode(user.getPassword()));
            }
        }

        return userRepository.save(user);
    }

    @Transactional
    public User getUserById(Long id) {
        return  userRepository.findById(id)
                .map(user -> {
                    // Инициализируем LAZY коллекцию
                    user.getRoles().size();
                    return user;
                })
                .orElseThrow(() -> new RuntimeException("Пользователь не найден с ID: " + id));
    }

    @Transactional
    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
}
