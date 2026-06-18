package com.eventease.EventEase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.eventease.EventEase.domain.User;
import com.eventease.EventEase.dto.UserRequestDTO;
import com.eventease.EventEase.dto.UserResponseDTO;
import com.eventease.EventEase.mapper.UserMapper;
import com.eventease.EventEase.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(
            @Valid @RequestBody UserRequestDTO userRequestDTO) {

        User user = UserMapper.toEntity(userRequestDTO);

        User savedUser = userService.createUser(user);

        UserResponseDTO response = UserMapper.toDTO(savedUser);

        return ResponseEntity.ok(response);
    }
}
