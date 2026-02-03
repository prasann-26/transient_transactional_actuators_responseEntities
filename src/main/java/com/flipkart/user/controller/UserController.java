package com.flipkart.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.flipkart.user.entity.UserEntity;
import com.flipkart.user.request.UserRequest;
import com.flipkart.user.service.UserService;

@RestController
@RequestMapping("/createUsers")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/users")
    public ResponseEntity<?> createUser(@RequestBody UserRequest request) {

        try {
            UserEntity user = userService.createUser(request);

            return ResponseEntity      
                    .status(HttpStatus.CREATED)
                    .body(user);

        } catch (Exception ex) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ex.getMessage());
        }
    }
}
