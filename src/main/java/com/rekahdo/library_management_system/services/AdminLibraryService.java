package com.rekahdo.library_management_system.services;

import com.rekahdo.library_management_system.dtos.BookDto;
import com.rekahdo.library_management_system.dtos.TransactionDto;
import com.rekahdo.library_management_system.dtos.UserDto;
import com.rekahdo.library_management_system.enums.BookStatus;
import com.rekahdo.library_management_system.enums.State;
import com.rekahdo.library_management_system.enums.Status;
import com.rekahdo.library_management_system.models.Library;
import com.rekahdo.library_management_system.utilities.PrintUtil;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static com.rekahdo.library_management_system.services.LibraryService.*;

public class AdminLibraryService {

    public static void dashboard() {
        while (true){
            PrintUtil.demarcator("admin dashboard");
            System.out.println("1. Manage Books");
            System.out.println("2. Manage Users");
            System.out.println("3. Manage Requests");
            System.out.println("4. Return Book");
            System.out.println("5. Transactions");
            choice = scanChoice(5);

            if(choice == State.RESTART.getCode()) continue;
            switch (choice){
                case 1: manageBooks(); break;
                case 2: manageUsers(); break;
                case 3: manageRequests(); break;
                case 4: returnBook(); break;
                case 5: transactions(); break;
            }

            break;
        }
    }

    public static void manageBooks() {
        while (true){
            PrintUtil.demarcator("Book Management");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. View Books");
            System.out.println("4. Search Book");
            choice = scanChoice(4);

            if(choice == State.RESTART.getCode()) continue;
            switch (choice){
                case 1: addBook(false); break;
                case 2: addBook(true); break;
                case 3: viewBooks(false); break;
                case 4: viewBooks(true); break;
            }

            break;
        }
    }

    public static void manageUsers() {
        while (true){
            PrintUtil.demarcator("User Management");
            System.out.println("1. View Users");
            System.out.println("2. Search User");
            choice = scanChoice(2);

            if(choice == State.RESTART.getCode()) continue;
            switch (choice){
                case 1: viewUsers(false); break;
                case 2: viewUsers(true); break;
            }

            break;
        }
    }

    public static void manageRequests(){
        while (true){
            PrintUtil.demarcator("Requests Management");
            System.out.println("1. View Requests");
            System.out.println("2. Approve Request");
            choice = scanChoice(2);

            if(choice == State.RESTART.getCode()) continue;
            switch (choice){
                case 1: viewRequests(false); break;
                case 2: viewRequests(true); break;
            }

            break;

        }
    }

    public static void returnBook(){
        while (true){
            PrintUtil.demarcator("Return Book");
            String refNo = scanStrAnswer("Enter Reference Number");

            if (Objects.equals(State.RESTART.name(), refNo))
                continue;

            Optional<TransactionDto> optional = Library.searchRequest(refNo, BookStatus.BORROWED);
            if (optional.isEmpty()) {
                PrintUtil.notFound("Borrowed book not found");
                continue;
            }

            state = confirm("Return Book?");
            if(Objects.equals(State.CONFIRM, state)){
                Status status = Library.returnBook(refNo);

                if(Objects.equals(Status.SUCCESS, status)){
                    PrintUtil.success("Book Returned Successfully");
                    manageRequests();
                    break;
                }else {
                    PrintUtil.error(status);
                }
            } else if (Objects.equals(State.CANCEL, state)) {
                manageRequests();
                break;
            } else if (Objects.equals(State.RESTART, state)) {
                viewRequests(true);
                break;
            }

        }
    }

    public static void transactions() {
        while (true){
            PrintUtil.demarcator("All Transaction");
            System.out.println("1. View Transactions");
            System.out.println("2. Search Transaction");
            choice = scanChoice(2);

            if(choice == State.RESTART.getCode()) continue;
            switch (choice){
                case 1: viewTransactions(false); break;
                case 2: viewTransactions(true); break;
            }

            break;
        }
    }

    public static void addBook(boolean update){
        while (true){
            PrintUtil.demarcator(update ? "Update book" : "Add New Book");

            int id = 0;
            if(update) {
                updateInstruction();
                id = scanIntAnswer("Enter Book ID");
                if (id == State.RESTART.getCode()) continue;
            }

            String title = scanStrAnswer("Enter Title");
            if(title.equalsIgnoreCase(State.RESTART.name())) continue;

            String author = scanStrAnswer("Enter Author");
            if(author.equalsIgnoreCase(State.RESTART.name())) continue;

            int quantity = scanIntAnswer("Enter Quantity");
            if(quantity == State.RESTART.getCode()) continue;

            String isbn = scanStrAnswer("Enter ISBN");
            if(isbn.equalsIgnoreCase(State.RESTART.name())) continue;

            state = confirm(update ? "Update book?" : "Add new book?");
            if(Objects.equals(State.CONFIRM, state)){
                PrintUtil.processing(update ? "Updating book" : "Adding book");

                Status status = Library.addBook(BookDto.builder().id(id).title(title)
                        .author(author).quantity(quantity).isbn(isbn).build(), update);

                if(Objects.equals(Status.SUCCESS, status))
                    PrintUtil.success(update ? "Book Updated successfully" : "Book Added successfully");
                else {
                    PrintUtil.error(status);
                    continue;
                }

                manageBooks();
                break;
            } else if(Objects.equals(State.CANCEL, state)){
                manageBooks();
                break;
            }
        }
    }

    public static void viewBooks(boolean search){
        while (true){
            PrintUtil.demarcator(search ? "Search Book" : "View Books");

            if(search){
                System.out.println("Search keywords: ID, Author, Title, ISBN");
                String keyword = scanStrAnswer("Search");

                if(Objects.equals(State.RESTART, state))
                    continue;

                List<BookDto> list = Library.searchBook(keyword);
                if(list.isEmpty()) {
                    PrintUtil.notFound("Book(s) not found");
                    continue;
                }

                list.forEach(item -> System.out.println(item.adminPagination()));
                continue;
            }else{
                state = Library.pagination(Library.viewBooks(), false);
                if(Objects.equals(State.RESTART, state))
                    continue;
            }

            break;
        }
    }

    public static void viewUsers(boolean search){
        while (true){
            PrintUtil.demarcator(search ? "Search User" : "View Users");

            if(search){
                System.out.println("Search keywords: ID, Username, Email");
                String keyword = scanStrAnswer("Search");

                if (Objects.equals(State.RESTART, state)) continue;

                List<UserDto> list = Library.searchUser(keyword);
                if (list.isEmpty()) {
                    PrintUtil.notFound("User(s) not found");
                    continue;
                }

                list.forEach(item -> System.out.println(item.printSearch()));
                continue;
            }else {
                state = Library.pagination(Library.viewUsers(), false);
                if (Objects.equals(State.RESTART, state)) continue;
            }

            break;
        }
    }

    public static void viewTransactions(boolean search){
        while (true){
            PrintUtil.demarcator(search ? "Search Transaction" : "View Transactions");

            if(search){
                System.out.println("Search keywords: ID, Reference Number, Status");
                String keyword = scanStrAnswer("Search");

                if (Objects.equals(State.RESTART, state))
                    continue;

                List<TransactionDto> list = Library.searchTransaction(keyword);
                if (list.isEmpty()) {
                    PrintUtil.notFound("Transaction(s) not found");
                    continue;
                }

                list.forEach(item -> System.out.println(item.adminPagination()));
                continue;
            }else {
                state = Library.pagination(Library.viewTransactions(), false);

                if (Objects.equals(State.RESTART, state))
                    continue;
            }

            break;
        }
    }

    public static void viewRequests(boolean approve){
        while (true){
            PrintUtil.demarcator(approve ? "Approve Request" : "View Requests");

            if(approve){
                String refNo = scanStrAnswer("Enter Reference Number");

                if (Objects.equals(State.RESTART.name(), refNo))
                    continue;

                Optional<TransactionDto> optional = Library.searchRequest(refNo, BookStatus.REQUESTED);
                if (optional.isEmpty()) {
                    PrintUtil.notFound("Request not found");
                    continue;
                }

                TransactionDto dto = optional.get();

                state = confirm("Approve Request\n%s".formatted(dto.approvalRequest()));
                if(Objects.equals(State.CONFIRM, state)){
                    PrintUtil.processing("Approving Request");
                    Status status = Library.approval(refNo);

                    if(Objects.equals(Status.SUCCESS, status)){
                        PrintUtil.success("Request Approved (Borrowed)");
                        manageRequests();
                        break;
                    }else {
                        PrintUtil.error(status);
                        continue;
                    }

                } else if (Objects.equals(State.CANCEL, state)) {
                    manageRequests();
                    break;
                } else if (Objects.equals(State.RESTART, state)) {
                    viewRequests(true);
                    break;
                }

                continue;
            }else {
                state = Library.pagination(Library.viewRequests(), false);

                if (Objects.equals(State.RESTART, state))
                    manageRequests();
            }

            break;
        }
    }

}
