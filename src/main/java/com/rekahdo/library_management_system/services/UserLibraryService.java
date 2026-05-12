package com.rekahdo.library_management_system.services;

import com.rekahdo.library_management_system.dtos.TransactionDto;
import com.rekahdo.library_management_system.enums.BookStatus;
import com.rekahdo.library_management_system.enums.State;
import com.rekahdo.library_management_system.enums.Status;
import com.rekahdo.library_management_system.models.Library;
import com.rekahdo.library_management_system.utilities.PrintUtil;

import java.util.List;
import java.util.Objects;

import static com.rekahdo.library_management_system.services.LibraryService.*;

public class UserLibraryService {

    public static void dashboard() {
        while (true){
            PrintUtil.demarcator("Welcome %s".formatted(user.getUsername()));
            System.out.println("1. Browse Books");
            System.out.println("2. Borrow Book");
            System.out.println("3. View Request");
            System.out.println("4. View Borrowed");
            System.out.println("5. History");
            choice = scanChoice(5);

            if(choice == State.RESTART.getCode()) continue;
            switch (choice){
                case 1: browseBooks(); break;
                case 2: borrowBook(); break;
                case 3: view(BookStatus.REQUESTED); break;
                case 4: view(BookStatus.BORROWED); break;
                case 5: view(BookStatus.RETURNED); break;
            }

            break;
        }
    }

    public static void browseBooks(){
        while (true){
            PrintUtil.demarcator("Browse Books");
            Library.pagination(Library.viewBooks(), true);
        }
    }

    public static void borrowBook() {
        while(true){
            PrintUtil.demarcator("Borrow Book");

            String isbn = scanStrAnswer("Enter Book ISBN");
            if(Objects.equals(State.RESTART.name(), isbn)) continue;

            state = confirm("Confirm Book Request");
            if(Objects.equals(State.CANCEL, state)){
                dashboard();
                break;
            } else if (Objects.equals(State.RESTART, state)) {
                borrowBook();
                break;
            }

            PrintUtil.processing("Validating request");
            status = Library.requestBorrow(isbn);
            if(Objects.equals(Status.SUCCESS, status)) {
                PrintUtil.success("Book Requested successfully");
                dashboard();
            }
            else {
                PrintUtil.error(status);
                continue;
            }

            break;
        }
    }

    private static void view(BookStatus status){
        while (true){
            String title = Objects.equals(BookStatus.RETURNED, status) ?
                    "Return Book History" : Objects.equals(BookStatus.BORROWED, status) ?
                    "Borrowed Books" : "Requested Book";

            PrintUtil.demarcator(title);
            List<TransactionDto> list = Library.userTransaction(status, user.getId());
            if(list.isEmpty()){
                if(Objects.equals(BookStatus.REQUESTED, status))
                    PrintUtil.empty("No Book Request Found");
                else if(Objects.equals(BookStatus.BORROWED, status))
                    PrintUtil.empty("No Borrowed Book Found");
                else if(Objects.equals(BookStatus.RETURNED, status))
                    PrintUtil.empty("No History Found");

                dashboard(); break;
            }

            state = Library.pagination(list, true);
            if(Objects.equals(State.RESTART, state)) dashboard();
        }
    }

}
