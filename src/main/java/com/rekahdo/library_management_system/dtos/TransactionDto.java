package com.rekahdo.library_management_system.dtos;

import com.rekahdo.library_management_system.entities.Book;
import com.rekahdo.library_management_system.enums.BookStatus;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@Builder
@ToString
public class TransactionDto implements Dto {

    private int id;
    private String refNo;
    private BookDto book;
    private UserDto user;
    private BookStatus status;
    private boolean returned;

    @ToString.Exclude
    private LocalDateTime issueDate;

    @ToString.Exclude
    private LocalDateTime returnDate;

    @Override
    public String adminPagination(){
        return """
                Transaction ID -> %d: {
                    [referenceNumber: %s], [bookId: %d], [userId: %d], [status: %s],
                    [returned: %s], [issueDate: %s], [returnDate: %s], [book-title: %s]
                }""".formatted(id, refNo, book.getId(), user.getId(), status, returned,
                    issueDate, returnDate, book.getTitle());
    }

    @Override
    public String userPagination() {
        return """
                Transaction Ref Number -> %s: {
                    [book_title: %s], [status: %s], [issueDate: %s]
                }""".formatted(refNo, book.getTitle(), status, issueDate);
    }

    public String approvalRequest(){
        return "Transaction ID -> %d: [referenceNumber: %s], [bookId: %d], [userId: %d], [issueDate: %s]"
                .formatted(id, refNo, book.getId(), user.getId(), issueDate);
    }
}
