package com.resuming.identity_service.controller;


import com.resuming.identity_service.entity.LoginRequest;
import com.resuming.identity_service.entity.User;
//import com.resuming.identity_service.repository.UserRepo;
import com.resuming.identity_service.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        System.out.println("Request reached");
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @RequestBody User dto) {

        if (service.existsByEmail(dto.getEmail())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("User already exists");
        }

        service.save(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User registered successfully");
    }


    @PostMapping(
            value = "/login",
            consumes = "application/json"
    )
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        System.out.println("reached"+request.getEmail());
        String email = request.getEmail().trim();
        boolean exists = service.existsByEmail(email);

        System.out.println("User exists: " + exists);

        if (exists) {
            return ResponseEntity.ok("Login Success");
        }


        if (service.existsByEmail(email)) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body("Login Success");
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("User not found");
    }


}