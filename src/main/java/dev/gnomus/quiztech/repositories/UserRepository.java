package dev.gnomus.quiztech.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import dev.gnomus.quiztech.domains.User;

@Repository
public interface UserRepository extends JpaRepository<User, UUID>{
}
