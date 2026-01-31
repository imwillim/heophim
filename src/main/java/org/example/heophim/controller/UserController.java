package org.example.heophim.controller;

import org.example.heophim.dto.RegisterUserRequestDto;
import org.example.heophim.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("api/v1")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping("register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterUserRequestDto request) {
        userService.register(request.getUsername(), request.getPassword());

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Created"));
    }
}
