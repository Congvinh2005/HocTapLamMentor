package com.springmasterclass.study.mapper;


import com.springmasterclass.study.dto.record.UserRequest;
import com.springmasterclass.study.dto.response.UserResponse;
import com.springmasterclass.study.entity.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {

    UserResponse toResponse (User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(source = "name", target = "name")
    User toEntity(UserRequest request);


    void updateUserMapper(UserRequest request, @MappingTarget User user);



}
