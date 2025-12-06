package dev.gnomus.quiztech.services;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import dev.gnomus.quiztech.domains.User;
import dev.gnomus.quiztech.repositories.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public ResponseEntity<List<String>> getAllUsers() {
        try {
            List<String> users = userRepository.findAll()
                    .stream()
                    .map(User::getUsername)
                    .toList();
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    public ResponseEntity<String> getUserById(UUID id) {
        try {
            return userRepository.findById(id)
                    .map(user -> ResponseEntity.ok(user.getUsername()))
                    .orElseGet(() -> ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }
}
