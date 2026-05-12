package com.rekahdo.library_management_system.dtos;

import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Data
@Builder
@ToString
public class BookDto implements Dto {

    private int id;
    private String title;
    private String author;
    private int quantity;

    @ToString.Exclude
    private boolean available;
    private String isbn;

    @Override
    public String adminPagination(){
        return """
                Book ID -> %d: {
                    [title: %s], [author: %s], [quantity: %d], [isbn: %s]
                }""".formatted(id, title, author, quantity, isbn);
    }

    @Override
    public String userPagination() {
        return """
                Book ISBN -> %s: {
                    [title: %s], [author: %s], [available: %s %s]
                }""".formatted(isbn, title, author, available, available ? "✅" : "❌");
    }

}
