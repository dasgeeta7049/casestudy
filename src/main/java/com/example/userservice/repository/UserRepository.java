package com.example.userservice.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.userservice.model.User;
import java.util.Optional;
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    
}


    
