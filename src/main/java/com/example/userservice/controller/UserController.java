package com.example.userservice.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.exception.UserNotFoundException;
import com.example.userservice.model.User;
import com.example.userservice.service.UserService;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    UserService userService;

   @PostMapping("/register")
   public ResponseEntity<GlobalResponseBody<User>> register(@RequestBody User user) {
    User savedUser = userService.register(user);
    GlobalResponseBody<User> response = new GlobalResponseBody<>("User registered successfully",201,savedUser) ;
    return ResponseEntity.status(201).body(response);
    
   }
    @PostMapping("/login")
    public ResponseEntity<GlobalResponseBody<User>> login(@RequestParam String email,@RequestParam String password) {
     
    Optional<User> user = userService.login(email, password);
    if (user.isPresent()) {
        return ResponseEntity.ok(
            new GlobalResponseBody<User>(
                "Login successful",
                200,
                user.get()
            )
        );
    }

    throw new UserNotFoundException("Invalid email or password");
    
}
}