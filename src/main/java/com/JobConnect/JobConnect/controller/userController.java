package com.JobConnect.JobConnect.controller;


import com.JobConnect.JobConnect.dto.userDto;
import com.JobConnect.JobConnect.dto.userResponseDto;
import com.JobConnect.JobConnect.service.userService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/users")
public class userController {

    private final userService service;

    @PostMapping
    public ResponseEntity<userResponseDto> saveUser(@RequestBody userDto dto)
    {
        userResponseDto userCreated= service.createUser(dto);
        return  ResponseEntity.status(HttpStatus.CREATED).body(userCreated);
    }

    @GetMapping
    public ResponseEntity<List<userResponseDto>> findAllUsers()
    {
        List<userResponseDto> users=service.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<userResponseDto> getById(@PathVariable Long id)
    {
       userResponseDto user =service.getUserById(id);
       return ResponseEntity.status(HttpStatus.OK).body(user);
    }
}
