package com.kms.primeira_api.controller;

import com.kms.primeira_api.domain.User;
import com.kms.primeira_api.dto.PagedData;
import com.kms.primeira_api.dto.UserRequestDto;
import com.kms.primeira_api.dto.mappers.UserRequestMapper;
import com.kms.primeira_api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;


@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private final UserRequestMapper mapper;

    public UserController(UserService userService, UserRequestMapper mapper) {
        this.userService = userService;
        this.mapper = mapper;
    }

    @PostMapping()
    public ResponseEntity<String> addUser(@Valid @RequestBody UserRequestDto dto){
        var user = mapper.toEntity(dto);
        this.userService.addUser(user);
        return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body("User created successfully");
    }

    @GetMapping()
    public ResponseEntity<PagedData<User>> getAllUsers(Pageable pagination){
        var users = this.userService.getAllUsers(pagination);
        return ResponseEntity.ok(users);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity deleteById(@PathVariable("id") String id){
        this.userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
