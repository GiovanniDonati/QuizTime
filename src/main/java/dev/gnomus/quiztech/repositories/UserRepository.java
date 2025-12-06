package dev.gnomus.quiztech.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.gnomus.quiztech.domains.User;

public interface UserRepository extends JpaRepository<User, UUID>{
}
