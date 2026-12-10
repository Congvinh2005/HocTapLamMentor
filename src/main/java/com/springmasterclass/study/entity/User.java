package com.springmasterclass.study.entity;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Component;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String name;
    private String address;

    @Column(name ="phone_number", length = 10)
    private String phone;
    @Column(unique = true)
    private String email;
    private String username;
    private String password;


}
