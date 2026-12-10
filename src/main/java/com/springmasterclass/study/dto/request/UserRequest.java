package com.springmasterclass.study.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRequest {
     String name;
     String address;
     String phone;
     String email;
     String username;
     String password;
}
