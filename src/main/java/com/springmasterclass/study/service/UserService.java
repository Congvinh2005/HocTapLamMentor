package com.springmasterclass.study.service;

import com.springmasterclass.study.dto.record.UserRequest;
import com.springmasterclass.study.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    void Create(UserRequest userRequest);

    void Update(String id, UserRequest userRequest);

    List<UserResponse> getAll();

    void delete(String id);
}
