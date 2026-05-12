package com.rekahdo.banking_application;

import java.math.BigDecimal;

public class BankAccount {

    String firstName;
    String lastName;
    String username;
    String password;

    String acctNumber;
    BigDecimal balance = BigDecimal.valueOf(0.0);
    String transactionPin;

    long startLine;
    long endLine;

    public BankAccount() {}

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setAcctNumber(String acctNumber) {
        this.acctNumber = acctNumber;
    }

    public void setBalance(String balance) {
        this.balance = new BigDecimal(balance);
    }

    public void addBalance(double balance) {
        this.balance = this.balance.add(BigDecimal.valueOf(balance));
    }

    public void subtractBalance(double balance) {
        this.balance = this.balance.subtract(BigDecimal.valueOf(balance));
    }

    public void setTransactionPin(String transactionPin) {
        this.transactionPin = transactionPin;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getAcctNumber() {
        return acctNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String viewBalance() {
        return balance.toPlainString();
    }

    public String getTransactionPin() {
        return transactionPin;
    }

    public void setStartLine(long startLine) {
        this.startLine = startLine;
    }

    public void setEndLine(long endLine) {
        this.endLine = endLine;
    }

    public long getStartLine() {
        return startLine;
    }

    public long getEndLine() {
        return endLine;
    }
}
