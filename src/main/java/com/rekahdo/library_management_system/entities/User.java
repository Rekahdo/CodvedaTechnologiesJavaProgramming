package com.rekahdo.library_management_system.entities;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class User implements Entity {

    private int id;
    private String username;
    private String password;
    private String email;
    private String phone;
    private LocalDateTime createdAt;

}
