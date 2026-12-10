package com.springmasterclass.study.service.impl;


import com.springmasterclass.study.common.ApiResponse;
import com.springmasterclass.study.dto.record.UserRequest;
import com.springmasterclass.study.dto.response.UserResponse;
import com.springmasterclass.study.entity.User;
import com.springmasterclass.study.mapper.UserMapper;
import com.springmasterclass.study.repository.UserRepository;
import com.springmasterclass.study.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class IUserService implements UserService {

    UserRepository userRepository;
    ModelMapper modelMapper;
    UserMapper userMapper;
    @Override
    public void Create(UserRequest userRequest) {
        User user  = userMapper.toEntity(userRequest);
        userRepository.save(user);
    }

    @Override
    public void Update(String id, UserRequest userRequest) {
        Optional<User> user = userRepository.findById(id);
        if ( user.isEmpty()){
            throw new IllegalArgumentException("User with id " + id + " not found");
        }

//        User userUpdate = user.get();
//        userUpdate.setName(userRequest.getName());
//        userUpdate.setAddress(userRequest.getAddress());
//        userUpdate.setEmail(userRequest.getEmail());
//        userUpdate.setPassword(userRequest.getPassword());
//        userUpdate.setUsername(userRequest.getUsername());
//        userUpdate.setPhone(userRequest.getPhone());

        User userUpdate = user.get();
        userMapper.updateUserMapper(userRequest, userUpdate);
        userRepository.save(userUpdate);

//
    }

//    @Override
//    public List<UserResponse> index() {
//        List<User> list = userRepository.findAll();
//        return list.stream().map(this::mapToResponse).toList();
//    }

    @Override
    public List<UserResponse> getAll() {
        List<User> list = userRepository.findAll();
        return list.stream().map(this::mapToResponse).toList();
    }


    @Override
    public void delete(String id) {
        Optional<User> user = userRepository.findById(id);
        if ( user.isEmpty()){
            throw new IllegalArgumentException("User with id " + id + " not found");
        }
        userRepository.delete(user.get());
//        userRepository.deleteById(id);
    }

//    private User mapToEntity(UserRequest userRequest) {
//        return User.builder()
//                .name(userRequest.getName())
//                .address(userRequest.getAddress())
//                .email(userRequest.getEmail())
//                .password(userRequest.getPassword())
//                .username(userRequest.getUsername())
//                .phone(userRequest.getPhone())
//                .build();
//    }
//    private UserResponse mapToResponse(User user) {
//        return UserResponse.builder()
//                .id(user.getId())
//                .name(user.getName())
//                .address(user.getAddress())
//                .email(user.getEmail())
//                .username(user.getUsername())
//                .phone(user.getPhone())
//                .build();
//    }

    // dùng modelMapper để map entity sang response
    private UserResponse mapToResponse(User user) {
//        UserResponse userResponse = modelMapper.map(user, UserResponse.class);
                return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .address(user.getAddress())
                .email(user.getEmail())
                .username(user.getUsername())
                .phone(user.getPhone())
                .build();
    }

//    private User mapToEntityWithMapper(UserRequest userRequest) {
//        return userMapper.toEntity(userRequest);
//    }
//
//    private UserResponse mapToResponseWithMapper(User user) {
//        return userMapper.toResponse(user);
//    }
}
