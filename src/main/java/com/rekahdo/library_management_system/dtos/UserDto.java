package com.rekahdo.library_management_system.dtos;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@Builder
public class UserDto implements Dto {

    private int id;
    private String username;

    @ToString.Exclude
    private String password;
    private String email;
    private String phone;
    private LocalDateTime createdAt;
    private boolean admin;

    @Override
    public String adminPagination(){
        return """
                User ID -> %d: {
                    [username: %s], [email: %s], [phone: %s], [createdAt: %s]
                }
                """.formatted(id, username, email, phone, createdAt);
    }

    @Override
    public String userPagination() {
        return """
                User Username -> %s: {
                    [email: %s], [phone: %s]
                }
                """.formatted(username, email, phone);
    }

    public String printSearch(){
        return """
                User ID -> %d: {
                    [username: %s], [email: %s],
                    [phone: %s], [createdAt: %s]
                }""".formatted(id, username, email, phone, createdAt);
    }

}
