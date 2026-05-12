package com.rekahdo.library_management_system.services;

import com.rekahdo.library_management_system.dtos.UserDto;
import com.rekahdo.library_management_system.enums.Command;
import com.rekahdo.library_management_system.enums.State;
import com.rekahdo.library_management_system.enums.Status;
import com.rekahdo.library_management_system.repos.UserRepo;
import com.rekahdo.library_management_system.utilities.PrintUtil;
import com.rekahdo.library_management_system.utilities.RegexUtil;

import java.io.IOException;
import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import java.util.Scanner;

public class LibraryService {

    public static final Scanner scanner = new Scanner(System.in);
    public static int choice;
    public static State state;
    public static Status status;
    public static UserDto user;

    public static int scanChoice(int max) {
        System.out.print("Answer: ");

        if(!scanner.hasNextInt()){
            String answer = scanner.nextLine();

            if(answer.startsWith("/")){
                Command returned = scanCommand(answer);
                if(returned == Command.COMMAND) {
                    return scanChoice(max);
                }
                if(returned == Command.RESTART) {
                    return State.RESTART.getCode();
                }
            }

            PrintUtil.error(Status.INVALID_NUMBER_INPUT_TYPE, true);
            return scanChoice(max);
        }

        choice = scanner.nextInt();
        if(choice < 1 || choice > max) {
            PrintUtil.error(Status.INVALID_CHOICE, true);
            scanner.nextLine();
            return scanChoice(max);
        }

        scanner.nextLine();
        return choice;
    }

    public static String scanStrAnswer(String question) {
        System.out.printf("%s: ", question);
        String answer = scanner.nextLine();

        if(answer.isBlank()){
            PrintUtil.error(Status.NULL_INPUT, true);
            return scanStrAnswer(question);
        }

        if(answer.startsWith("/")){
            Command returned = scanCommand(answer);
            if(returned == Command.COMMAND)
                return scanStrAnswer(question);
            if(returned == Command.RESTART)
                return State.RESTART.name();
        }

        return answer;
    }

    public static int scanIntAnswer(String question) {
        System.out.printf("%s: ", question);

        if(!scanner.hasNextInt()){
            String answer = scanner.nextLine();

            if(answer.startsWith("/")){
                Command returned = scanCommand(answer);
                if(returned == Command.COMMAND) {
                    return scanIntAnswer(question);
                }
                if(returned == Command.RESTART) {
                    return State.RESTART.getCode();
                }
            }

            PrintUtil.error(Status.INVALID_NUMBER_INPUT_TYPE, true);
            return scanIntAnswer(question);
        }

        choice = scanner.nextInt();
        if(choice < 0) {
            PrintUtil.error(Status.NEGATIVE_INPUT, true);
            scanner.nextLine();
            return scanIntAnswer(question);
        }

        scanner.nextLine();
        return choice;
    }

    public static Command scanCommand(String command) {
        if(command.equalsIgnoreCase(Command.DASHBOARD.getCommand())) {
            lunch(); return Command.DASHBOARD;
        }

        if(command.equalsIgnoreCase(Command.LOGOUT.getCommand())) {
            logout(); return Command.LOGOUT;
        }

        if(command.equalsIgnoreCase(Command.EXIT.getCommand())) {
            exit(); return Command.EXIT;
        }

        if(command.equalsIgnoreCase(Command.COMMAND.getCommand())) {
            viewCommand();
            return Command.COMMAND;
        }

        if(command.equalsIgnoreCase(Command.RESTART.getCommand())) {
            return Command.RESTART;
        }

        return Command.UNKNOWN;
    }

    public static void viewCommand(){
        PrintUtil.demarcator("program commands - case-insensitive");
        Arrays.stream(Command.values()).filter(command -> command != Command.UNKNOWN)
                .forEach(commands -> System.out.printf("'%s' - %s\n",
                        commands.getCommand().toUpperCase(), commands.getAction()));
        System.out.println();
    }

    public static void lunch() {
        Optional<UserDto> optional;
        try {optional = UserService.authUser();}
        catch (IOException e) {throw new RuntimeException(e);}

        if(optional.isPresent()){
            user = optional.get();
            dashboard();
            return;
        }

        while (true){
            PrintUtil.demarcator("Welcome To The Library Management System");
            System.out.println("Enter '/c' Anytime To View Possible Program Commands");
            System.out.println("1. Login️ To Account");
            System.out.println("2. Create An Account");
            choice = scanChoice(2);

            if(choice == State.RESTART.getCode()) continue;
            switch (choice){
                case 1: login(); break;
                case 2: signup(); break;
            }

            break;
        }
    }

    public static void login() {
        while (true){
            PrintUtil.demarcator("Login");
            String username = scanStrAnswer("Enter Username");
            if(username.equalsIgnoreCase(State.RESTART.name())) continue;

            String password = scanStrAnswer("Enter Password");
            if(password.equalsIgnoreCase(State.RESTART.name())) continue;

            PrintUtil.processing("validating account");
            Status status = UserService.validate(username, password);
            if(Objects.equals(Status.ACCOUNT_NOT_FOUND, status)) {
                PrintUtil.error(status);

                state = yesNo("Sign up Instead?");
                if(Objects.equals(State.YES, state)) signup();
                else if (Objects.equals(State.NO, state)) lunch();
                else if(Objects.equals(State.RESTART, state)) login();
                break;
            }

            if(Objects.equals(Status.INCORRECT_PASSWORD, status)){
                PrintUtil.error(status);
                continue;
            }

            if(Objects.equals(Status.SUCCESS, status)){
                user = UserService.getUser();
                try {UserService.login(user.getUsername());}
                catch (IOException e) {throw new RuntimeException(e);}
                dashboard(); break;
            }

        }
    }

    public static void signup() {
        while (true){
            PrintUtil.demarcator("Sign Up");
            String username = validUsername();
            if(username.equalsIgnoreCase(State.RESTART.name())) continue;

            String password = validPassword();
            if(password.equalsIgnoreCase(State.RESTART.name())) continue;

            String email = validEmail();
            if(email.equalsIgnoreCase(State.RESTART.name())) continue;

            String phone = validPhone();
            if(phone.equalsIgnoreCase(State.RESTART.name())) continue;

            state = confirm("Confirm sign up!");
            if(Objects.equals(State.CONFIRM, state)) {
                PrintUtil.processing("Creating Account");

                UserService.createUser(UserDto.builder()
                        .username(username).password(password)
                        .email(email).phone(phone).build());

                PrintUtil.success("Account Created Successfully");
                login(); break;
            }
            else if (Objects.equals(State.CANCEL, state)) {
                state = yesNo("login instead?");
                if(Objects.equals(State.YES, state)) login();
                else if (Objects.equals(State.NO, state)) lunch();
                else if (Objects.equals(State.RESTART, state)) signup();
                break;
            }

            // It will continue even if the state is RESTART
        }
    }

    public static void logout() {
        PrintUtil.demarcator();
        System.out.println("Logout".toUpperCase());
        state = yesNo("Are you sure?");
        if(Objects.equals(State.YES, state)) {
            user = null;
            try {UserService.logout();}
            catch (IOException e) {throw new RuntimeException(e);}
            lunch();
        }
        else if (Objects.equals(State.NO, state)) dashboard();
        else if (Objects.equals(State.RESTART, state)) logout();
    }

    public static void exit(){
        PrintUtil.demarcator();
        scanner.close();
        System.exit(0);
    }

    public static State yesNo(String message) {
        boolean hasMessage = !message.isBlank();

        while (true){
            PrintUtil.demarcator();
            if(hasMessage) System.out.printf("%s\n".toUpperCase(), message);
            System.out.printf("%s1. Yes\n", (hasMessage ? "" : "\n"));
            System.out.println("2. No");
            choice = scanChoice(2);

            if(choice == State.RESTART.getCode())
                return State.RESTART;

            switch (choice){
                case 1: return State.YES;
                case 2: return State.NO;
            }

            break;
        }

        return State.INVALID;
    }

    public static State confirm(String message) {
        boolean hasMessage = !message.isBlank();

        while (true){
            PrintUtil.demarcator();
            if(hasMessage) System.out.printf("%s\n".toUpperCase(), message);
            System.out.printf("%s1. Confirm\n", (hasMessage ? "" : "\n"));
            System.out.println("2. Cancel");
            choice = scanChoice(2);

            if(choice == State.RESTART.getCode())
                return State.RESTART;

            switch (choice){
                case 1: return State.CONFIRM;
                case 2: return State.CANCEL;
            }

            break;
        }

        return State.INVALID;
    }

    public static String validUsername() {
        while (true) {
            String input = scanStrAnswer("Enter Username");

            if (!input.matches(RegexUtil.USERNAME)) {
                PrintUtil.error(Status.INVALID_USERNAME, true);
                continue;
            }

            return input;
        }
    }

    public static String validPassword() {
        while (true) {
            String input = scanStrAnswer("Enter Password");

            if (!input.matches(RegexUtil.PASSWORD)) {
                PrintUtil.error(Status.INVALID_PASSWORD, true);
                continue;
            }

            return input;
        }
    }

    public static String validEmail() {
        while (true) {
            String input = scanStrAnswer("Enter Email");

            if (!input.matches(RegexUtil.EMAIL)) {
                PrintUtil.error(Status.INVALID_EMAIL, true);
                continue;
            }

            if(UserRepo.getInstance().existsByEmail(input)) {
                PrintUtil.error(Status.ACCOUNT_EXISTS, true);
                continue;
            }

            return input;
        }
    }

    public static String validPhone() {
        while (true) {
            String input = scanStrAnswer("Enter Phone");

            if (!input.matches(RegexUtil.PHONE)) {
                PrintUtil.error(Status.INVALID_PHONE, true);
                continue;
            }

            return input;
        }
    }

    static void updateInstruction(){
        System.out.println("Note");
        System.out.println("- Enter 'NA' to ignore text field");
        System.out.println("- Enter '0' to ignore digit field");
    }

    public static void dashboard() {
        if(user.isAdmin()) AdminLibraryService.dashboard();
        else UserLibraryService.dashboard();
    }

}
