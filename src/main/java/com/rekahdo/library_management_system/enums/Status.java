package com.rekahdo.library_management_system.enums;

import com.rekahdo.library_management_system.utilities.GenUtil;
import lombok.Getter;

@Getter
public enum Status {

    SUCCESS(GenUtil.status(), "Successful"),
    PROCESSING(GenUtil.status(), "Processing request"),
    CANCELLED(GenUtil.status(), "Request cancelled"),
    EMPTY(GenUtil.status(), "Successful but empty result"),
    ACCOUNT_NOT_FOUND(GenUtil.status(), "Account does not exist"),
    INCORRECT_PASSWORD(GenUtil.status(), "Password is incorrect"),
    NOT_FOUND(GenUtil.status(), "Resource not found"),
    BOOK_ID_FOUND(GenUtil.status(), "Book ID exist"),
    BOOK_ISBN_FOUND(GenUtil.status(), "Book ISBN exist"),
    BOOK_NOT_FOUND(GenUtil.status(), "Book not found"),
    INVALID_CHOICE(GenUtil.status(), "Invalid choice"),
    INVALID_USERNAME(GenUtil.status(), "Invalid. Enter 3 - 10 characters (a-z, A-Z, 0-9, dot, underscore,). E.g (Rekahdo)"),
    INVALID_PASSWORD(GenUtil.status(), "Invalid. Enter 5 - 20 characters (a-z, A-Z, 0-9, dot, underscore, @). E.g (Rekahdo)"),
    INVALID_EMAIL(GenUtil.status(), "Invalid. Enter a valid email. E.g (okaforrichard76@gmail.com)"),
    INVALID_PHONE(GenUtil.status(), "Invalid. Enter a valid phone number. E.g (+2349059405621)"),
    ACCOUNT_EXISTS(GenUtil.status(), "Account with email exists"),
    NEGATIVE_INPUT(GenUtil.status(), "Can not accept negative number"),
    NULL_INPUT(GenUtil.status(), "Can not accept null or empty value"),
    DUPLICATE_BOOK_REQUEST(GenUtil.status(), "You already requested for this book"),
    UNRETURNED_BOOK(GenUtil.status(), "You have not yet returned this book"),
    BOOK_UNAVAILABLE(GenUtil.status(), "Book is unavailable"),
    REQUESTED_BOOK_NOT_FOUND(GenUtil.status(), "Book requested not found"),
    BORROWED_BOOK_NOT_FOUND(GenUtil.status(), "Book borrowed not found"),
    INVALID_NUMBER_INPUT_TYPE(GenUtil.status(), "Invalid input type! Numbers only");

    final Integer code;
    final String message;

    Status(Integer code, String message) {
        this.code = code;
        this.message = message.toUpperCase();
    }
}
