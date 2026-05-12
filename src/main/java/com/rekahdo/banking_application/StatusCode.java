package com.rekahdo.banking_application;

public enum StatusCode {

    SUCCESS(Utility.codeGen(), "Operation Was Successful"),
    INTERNAL_ERROR(Utility.codeGen(), "Unexpected Internal Error"),
    USERNAME_EXIST(Utility.codeGen(), "Username Exist"),
    ACCOUNT_EXIST(Utility.codeGen(), "Account Already Exist"),
    ACCOUNT_NOT_FOUND(Utility.codeGen(), "User Account Not Found"),
    INSUFFICIENT_FUNDS(Utility.codeGen(), "Insufficient Funds"),
    INCORRECT_CREDENTIALS(Utility.codeGen(), "Incorrect Login Credentials"),
    INVALID_NAME_INPUT(Utility.codeGen(), "Should be alphabets. 2 or more characters long"),
    INCORRECT_PASSWORD(Utility.codeGen(), "Password is incorrect"),
    INVALID_PIN_INPUT(Utility.codeGen(), "Transaction Pin should be 4 digits only. E.g 0000"),
    PIN_UNMATCHED(Utility.codeGen(), "Transaction Pin does not match"),
    INCORRECT_PIN(Utility.codeGen(), "Transaction Pin is incorrect"),
    INVALID_ACCOUNT_NUMBER(Utility.codeGen(), "Account number is not valid"),
    INVALID_AMOUNT_TYPE(Utility.codeGen(), "Amount should contain digits only"),
    INVALID_AMOUNT_VALUE(Utility.codeGen(), "Amount can not be '0' nor below '0'"),
    INVALID_INPUT_TYPE(Utility.codeGen(), "Invalid input type! Numbers only"),
    INVALID_CHOICE_RANGE(Utility.codeGen(), "Invalid choice. Choose within the range"),
    UNACCEPTABLE_ACCOUNT_NUMBER(Utility.codeGen(), "Can not send to self"),
    SAME_ACCOUNT_NUMBER(Utility.codeGen(), "Account number should be your account number"),
    DIFFERENT_ACCOUNT_NUMBER(Utility.codeGen(), "Enter a different account number"),
    INCOMPLETE_OPERATION(Utility.codeGen(), "You were unable to complete this operation");

    final Integer code;
    final String message;

    StatusCode(Integer code, String message) {
        this.code = code;
        this.message = message.toUpperCase();
    }
}
