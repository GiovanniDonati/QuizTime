package dev.gnomus.quiztech.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.gnomus.quiztech.domain.User;

public interface UserRepository extends JpaRepository<User, UUID>{
}
