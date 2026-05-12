package com.rekahdo.library_management_system.entities;

import com.rekahdo.library_management_system.dtos.Dto;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Book implements Entity {

    private int id;
    private String title;
    private String author;
    private int quantity;
    private String isbn;

}
