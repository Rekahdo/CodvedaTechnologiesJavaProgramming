package com.rekahdo.library_management_system.entities;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Transaction implements Entity {

    private int id;
    private String refNo;
    private Book book;
    private User user;
    private String status;
    private LocalDateTime issueDate;
    private LocalDateTime returnDate;

}
