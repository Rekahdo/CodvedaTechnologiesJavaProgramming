package com.rekahdo.banking_application;

public enum Operation {

    TRANSFER("transfer to an account", true, true, true, "transfer to account", "You successfully sent"),
    DEPOSIT("deposit to an account", false, true, false, "deposit into account", "You successfully deposited"),
    WITHDRAW("withdraw from your account", false, false, false, "withdraw from account", "You successfully withdrew");

    final String title;
    final boolean showBalance;
    final boolean requestAccountNumber;
    final boolean removeSelf;
    final String operationMessage;
    final String successMessage;

    Operation(String title, boolean showBalance, boolean requestAccountNumber, boolean removeSelf, String operationMessage, String successMessage) {
        this.title = title;
        this.showBalance = showBalance;
        this.requestAccountNumber = requestAccountNumber;
        this.removeSelf = removeSelf;
        this.operationMessage = operationMessage;
        this.successMessage = successMessage;
    }
}
