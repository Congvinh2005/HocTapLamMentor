package com.springmasterclass.study.controller;


import com.springmasterclass.study.common.ApiResponse;
import com.springmasterclass.study.common.BassController;
import com.springmasterclass.study.dto.record.UserRequest;
import com.springmasterclass.study.dto.response.UserResponse;
import com.springmasterclass.study.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor

public class UserController extends BassController {
    UserService userService;

    @GetMapping
//    public ResponseEntity<List<UserResponse>> showListUsers() {
//        List<UserResponse> userResponses = userService.index();
//        return new ResponseEntity<>(userService.index(), HttpStatus.OK);
//
//    }
    public ApiResponse<List<UserResponse>> showListUsers() {
        return createSuccessResponse(userService.getAll());
    }

//    @GetMapping
//    public ResponseEntity<List<UserResponse>> showListUsers() {
//        return ResponseEntity.ok(userService.index());
//    }

    @PostMapping
    public ApiResponse<String> createNewUser(@Valid @RequestBody UserRequest userRequest) {
        userService.Create(userRequest);
//        return new ResponseEntity<>("Create a new user successfully ", HttpStatus.CREATED);
        return createSuccessResponse("Create a new user successfully");
    }



    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable("id") String id,@RequestBody UserRequest userRequest) {
        userService.Update(id, userRequest);
        return new ResponseEntity<>("update a user successfully ", HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable("id") String id) {
        userService.delete(id);
        return new ResponseEntity<>("delete a user successfully ", HttpStatus.OK);
    }
}
