package com.rekahdo.banking_application;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

public class Bank {

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<BankAccount> accounts = new ArrayList<>();
    private static final String nameRegex = "[a-zA-Z]{2,}";
    private static final String pPinRegex = "[0-9]{4}";
    private static final String acctNumRegex = "[0-9]{6}";
    private static int choice;
    private static BankAccount account;
    private static String username;
    private static String password;
    private static String user;
    private static Operation operation;

    private static int scanChoice(int max){
        if(!scanner.hasNextInt()){
            Utility.printError(StatusCode.INVALID_INPUT_TYPE);
            scanner.nextLine();
            return State.INVALID.code;
        }

        choice = scanner.nextInt();
        if(choice < 1 || choice > max) {
            Utility.printError(StatusCode.INVALID_CHOICE_RANGE);
            scanner.nextLine();
            return State.INVALID.code;
        }

        Utility.delimeter(false);
        scanner.nextLine();
        return choice;
    }

    private static void lunch() {

        while (true){
            System.out.println("\nWelcome To Simple Banking Application".toUpperCase());
            System.out.println("1. Login️ To Account");
            System.out.println("2. Create An Account");
            System.out.println("3. Exit Application");
            System.out.print("Answer: ");
            choice = scanChoice(3);

            if(choice == State.INVALID.code)
                continue;

            switch (choice){
                case 1: login(); break;
                case 2: signup(); break;
                case 3: exit(); break;
            }

            break;
        }
    }

    private static void login(){
        while (true){
            System.out.println("\nLogin".toUpperCase());
            enterUsername();
            enterPassword();

            Optional<BankAccount> optional = Database.findByUsername(username);

            if(optional.isEmpty()) {
                Utility.printError(StatusCode.ACCOUNT_NOT_FOUND);

                choice = yesNo("Sign up Instead?");
                if(choice == State.YES.code) {
                    signup(); break;
                }

                continue;
            }

            account = optional.get();
            if(Objects.equals(password, account.getPassword())){
                Utility.delimeter(false);
                dashboard(); break;
            }else{
                Utility.printError(StatusCode.INCORRECT_PASSWORD);
            }

        }
    }

    private static void signup(){
        account = new BankAccount();
        System.out.println("\nSign Up".toUpperCase());

        validFirstName();
        validLastName();
        validPin();
        validUsername();
        enterPassword();

        while (true){
            account.setPassword(password);
            StatusCode code = Database.insert(account);

            if (Objects.equals(code, StatusCode.SUCCESS)) {
                System.out.println("Account Successfully Created");
                login();
                break;
            }
            else if (Objects.equals(code, StatusCode.USERNAME_EXIST)) {
                Utility.printError(StatusCode.ACCOUNT_EXIST);

                choice = yesNo("Login Instead?");
                if(choice == State.YES.code) {
                    login(); break;
                }

                validUsername();
            }
        }
    }

    private static void logout(){
        System.out.println("\nLogout".toUpperCase());
        choice = yesNo("Are you sure?");
        if(choice == State.YES.code)
            lunch();
        else dashboard();
    }

    private static void exit(){
        scanner.close();
        System.exit(0);
    }

    private static void dashboard(){
        while (true){
            System.out.printf("\nHello %s".toUpperCase(), account.getUsername());
            System.out.printf("\nAccount Balance: %s\n".toUpperCase(), account.viewBalance());
            System.out.println("1. View Account Details");
            System.out.println("2. Transfer Cash");
            System.out.println("3. Deposit Cash");
            System.out.println("4. Withdraw Cash");
            System.out.println("5. Logout");
            System.out.println("6. Exit Application");
            System.out.print("Answer: ");
            choice = scanChoice(6);

            if(choice == State.INVALID.code)
                continue;

            switch (choice){
                case 1: details(); break;
                case 2: transfer(); break;
                case 3: deposit(); break;
                case 4: withdraw(); break;
                case 5: logout(); break;
                case 6: exit(); break;
            }

            break;
        }
    }

    private static void Dashboard(){

    }

    private static void adminDashboard(){

    }

    private static void details(){
        System.out.printf("""
                        \nACCOUNT INFORMATION
                        - First Name:		 %s
                        - Last Name:		 %s
                        - Account Number:	 %s
                        - Balance:			 %s
                        - Payment PIN:		 %s
                        """,
                account.getFirstName(), account.getLastName(), account.getAcctNumber(),
                account.getBalance(), account.getTransactionPin());

        dashboard();
    }

    private static int yesNo(String message){
        boolean isNull = message == null;

        while (true){
            if(!isNull)
                System.out.printf("\n%s\n".toUpperCase(), message);

            System.out.printf("%s1. Yes\n", (isNull ? "\n" : ""));
            System.out.println("2. No");
            System.out.print("Answer: ");
            choice = scanChoice(3);

            if(choice == State.INVALID.code)
                continue;

            switch (choice){
                case 1: return State.YES.code;
                case 2: return State.NO.code;
            }

            break;
        }

        return State.INVALID.code;
    }

    private static int yesNo(){
        return yesNo(null);
    }

    private static int confirmation(String message){
        boolean isNull = (message == null);

        while (true){
            if(!isNull)
                System.out.printf("\n%s\n".toUpperCase(), message);

            System.out.println("1. Confirm");
            System.out.println("2. Re-enter");
            System.out.println("3. Cancel");
            System.out.print("Answer: ");
            choice = scanChoice(3);

            if(choice == State.INVALID.code)
                continue;

            switch (choice){
                case 1: return State.CONFIRM.code;
                case 2: return State.RE_ENTER.code;
                case 3: return State.CANCEL.code;
            }

            break;
        }

        return State.INVALID.code;
    }

    private static int confirmation(){
        return confirmation(null);
    }

    private static void enterUsername(){
        System.out.print("Enter Username: ");
        username = scanner.nextLine();
    }

    private static void enterPassword(){
        System.out.print("Enter Password: ");
        password = scanner.nextLine();
    }

    private static void validUsername(){
        while (true) {
            System.out.print("Enter Username: ");
            String username = scanner.nextLine();

            if (!username.matches(nameRegex)) {
                Utility.printError(StatusCode.INVALID_NAME_INPUT);
                continue;
            }

            account.setUsername(username);
            break;
        }
    }

    private static void validFirstName(){
        while (true) {
            System.out.print("Enter First Name: ");
            String firstname = scanner.nextLine();

            if (!firstname.matches(nameRegex)) {
                Utility.printError(StatusCode.INVALID_NAME_INPUT);
                continue;
            }

            account.setFirstName(firstname);
            break;
        }
    }

    private static void validLastName(){
        while (true) {
            System.out.print("Enter Last Name: ");
            String lastname = scanner.nextLine();

            if (!lastname.matches(nameRegex)) {
                Utility.printError(StatusCode.INVALID_NAME_INPUT);
                continue;
            }

            account.setLastName(lastname);
            break;
        }
    }

    private static void validPin(){
        while (true) {
            System.out.print("Enter 4 Digit Payment Pin: ");
            String paymentPin = scanner.nextLine();

            if (!paymentPin.matches(pPinRegex)) {
                Utility.printError(StatusCode.INVALID_PIN_INPUT);
                continue;
            }

            System.out.print("Confirm Payment Pin: ");
            String again = scanner.nextLine();

            if(!paymentPin.equals(again)) {
                Utility.printError(StatusCode.PIN_UNMATCHED);
                continue;
            }

            account.setTransactionPin(paymentPin);
            break;
        }
    }

    private static String enterAcctNumber(){
        String accountNumber;

        while (true) {
            System.out.print("\nEnter Account Number: ");
            accountNumber = scanner.nextLine();

            if(accountNumber.equalsIgnoreCase("x")){
                dashboard();
                break;
            }

            if(accountNumber.equalsIgnoreCase("self"))
                accountNumber = account.getAcctNumber();

            if (!accountNumber.matches(acctNumRegex)) {
                Utility.printError(StatusCode.INVALID_ACCOUNT_NUMBER);
                continue;
            }

            break;
        }

        return accountNumber;
    }

    private static double enterAmount(){
        double amount = 0;

        while (true) {
            System.out.print("\nEnter Amount: ");

            if(scanner.hasNextDouble()){
                amount = scanner.nextDouble();
                scanner.nextLine();
            }
            else if(scanner.hasNextLine()){
                if(scanner.nextLine().equalsIgnoreCase("x")) {
                    dashboard();
                    break;
                }
            }
            else {
                Utility.printError(StatusCode.INVALID_AMOUNT_TYPE);
                scanner.nextLine();
                continue;
            }

            break;
        }

        return amount;
    }

    private static String verifyAcctNumber(Operation operation){
        String accountNumber;

        while (true){
            if(operation.requestAccountNumber) {
                accountNumber = enterAcctNumber();

                user = Database.verifyAccount(accountNumber);
                if(user == null) {
                    Utility.printError(StatusCode.ACCOUNT_NOT_FOUND);
                    continue;
                }

                if (operation.removeSelf & Objects.equals(account.getAcctNumber(), accountNumber)) {
                    Utility.printError(StatusCode.DIFFERENT_ACCOUNT_NUMBER);
                    continue;
                }

                System.out.printf("\nAccount: %s\n".toUpperCase(), user);

                choice = confirmation();
                if (choice == State.CONFIRM.code)
                    break;
                else if (choice == State.RE_ENTER.code)
                    continue;
                else if (choice == State.CANCEL.code)
                    dashboard();
            }
            else accountNumber = account.getAcctNumber();

            break;
        }

        return accountNumber;
    }

    private static double verifyAmount(){
        double amount;

        while (true){
            amount = enterAmount();

            boolean hasEnoughFund = account.getBalance().doubleValue() > BigDecimal.valueOf(amount).doubleValue();
            if(List.of(Operation.TRANSFER, Operation.WITHDRAW).contains(operation) && !hasEnoughFund){
                Utility.printError(StatusCode.INSUFFICIENT_FUNDS);
                System.out.printf("Balance: %s".toUpperCase(), account.viewBalance());
                continue;
            }

            if(BigDecimal.valueOf(amount).doubleValue() <= 0){
                Utility.printError(StatusCode.INVALID_AMOUNT_VALUE);
                continue;
            }

            choice = confirmation();
            if (choice == State.CONFIRM.code)
                break;
            else if (choice == State.RE_ENTER.code)
                continue;
            else if (choice == State.CANCEL.code)
                dashboard();

            break;
        }

        return amount;
    }

    private static boolean verifyPin(){
        int trail = 3;

        if(List.of(Operation.TRANSFER, Operation.WITHDRAW).contains(operation)) {
            while (true) {
                System.out.printf("\nEnter Payment Pin. Trail: %s/3".toUpperCase(), trail);
                System.out.print("\nPIN: ");
                String pin = scanner.nextLine();

                if (pin.equalsIgnoreCase("x")) {
                    dashboard();
                    break;
                } else if (!Objects.equals(account.getTransactionPin(), pin)) {
                    Utility.printError(StatusCode.INCORRECT_PIN);
                    trail -= 1;

                    if (trail == 0) {
                        Utility.printError(StatusCode.INCOMPLETE_OPERATION);
                        dashboard();
                        return false;
                    }
                } else
                    return true;
            }
        } else return operation == Operation.DEPOSIT;

        return false;
    }

    private static void proceed(){
        System.out.printf("\n%s.".toUpperCase(), operation.title);
        System.out.println("\nEnter 'X' to cancel operation".toUpperCase());

        if(operation.showBalance)
            System.out.printf("\nBalance: %s".toUpperCase(), account.viewBalance());

        String accountNumber = verifyAcctNumber(operation);
        double amount = verifyAmount();

        if(operation != Operation.DEPOSIT)
            System.out.printf("\n%s - %s - %s".toUpperCase(),
                    operation.operationMessage, user, accountNumber);

        if(verifyPin()) {
            if (Objects.equals(Operation.TRANSFER, operation))
                account = Database.transfer(account, accountNumber, amount);
            else if (Objects.equals(Operation.DEPOSIT, operation))
                account = Database.deposit(account, accountNumber, amount);
            else if (Objects.equals(Operation.WITHDRAW, operation))
                account = Database.withdraw(account, amount);

            if (operation != Operation.WITHDRAW)
                System.out.printf("\n%s '%s' to '%s - %s'\n".toUpperCase(),
                        operation.successMessage, amount, user, accountNumber);
            else System.out.printf("\n%s '%s' from your account\n".toUpperCase(),
                    operation.successMessage, amount);
        }

        dashboard();
    }

    private static void transfer(){
        operation = Operation.TRANSFER;
        proceed();
    }

    private static void deposit(){
        operation = Operation.DEPOSIT;
        proceed();
    }

    private static void withdraw(){
        operation = Operation.WITHDRAW;
        proceed();
    }

    public static void main(String[] args) throws IOException {
        lunch();
    }

}
