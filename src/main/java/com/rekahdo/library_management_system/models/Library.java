package com.rekahdo.library_management_system.models;

import com.rekahdo.library_management_system.dtos.BookDto;
import com.rekahdo.library_management_system.dtos.Dto;
import com.rekahdo.library_management_system.dtos.TransactionDto;
import com.rekahdo.library_management_system.dtos.UserDto;
import com.rekahdo.library_management_system.entities.Book;
import com.rekahdo.library_management_system.entities.Transaction;
import com.rekahdo.library_management_system.entities.User;
import com.rekahdo.library_management_system.enums.BookStatus;
import com.rekahdo.library_management_system.enums.Page;
import com.rekahdo.library_management_system.enums.State;
import com.rekahdo.library_management_system.enums.Status;
import com.rekahdo.library_management_system.mappers.BookMapper;
import com.rekahdo.library_management_system.mappers.TransactionMapper;
import com.rekahdo.library_management_system.mappers.UserMapper;
import com.rekahdo.library_management_system.repos.BookRepo;
import com.rekahdo.library_management_system.repos.TransactionRepo;
import com.rekahdo.library_management_system.repos.UserRepo;
import com.rekahdo.library_management_system.utilities.Utility;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.IntStream;

import static com.rekahdo.library_management_system.services.LibraryService.*;

public class Library {

    private static final BookRepo bookRepo = BookRepo.getInstance();
    private static final BookMapper bookMapper = BookMapper.getInstance();
    private static List<BookDto> bookDtos = Collections.emptyList();

    private static final UserRepo userRepo = UserRepo.getInstance();
    private static final UserMapper userMapper = UserMapper.getInstance();
    private static List<UserDto> userDtos = Collections.emptyList();

    private static final TransactionRepo transactionRepo = TransactionRepo.getInstance();
    private static final TransactionMapper transactionMapper = TransactionMapper.getInstance();
    private static List<TransactionDto> transactionDtos = Collections.emptyList();

    public static Status addBook(BookDto dto, boolean update){
        if(update){
            Optional<Book> optional = bookRepo.findById(dto.getId());
            if(optional.isEmpty()) return Status.BOOK_NOT_FOUND;

            Book book = optional.get();
            bookRepo.update(bookMapper.updateEntity(bookMapper.toEntity(dto).get(), book));
        }else{
            Optional<Book> optional = bookRepo.findByISBN(dto.getIsbn());
            if(optional.isPresent())
                if(optional.get().getIsbn().equalsIgnoreCase(dto.getIsbn()))
                    return Status.BOOK_ISBN_FOUND;

            bookRepo.insert(bookMapper.toEntity(dto).get());
        }

        return Status.SUCCESS;
    }

    public static List<BookDto> viewBooks(){
        List<Book> books = bookRepo.findAll();
        bookDtos = bookMapper.toDtos(books);
        return bookDtos;
    }

    public static List<UserDto> viewUsers(){
        List<User> users = userRepo.findAll();
        userDtos = userMapper.toDtos(users);
        return userDtos;
    }

    public static List<TransactionDto> viewRequests(){
        List<Transaction> transactions = transactionRepo.findByStatus(BookStatus.REQUESTED);
        transactionDtos = transactionMapper.toDtos(transactions);
        return transactionDtos;
    }

    public static List<TransactionDto> viewTransactions(){
        List<Transaction> transactions = transactionRepo.findAll();
        transactionDtos = transactionMapper.toDtos(transactions);
        return transactionDtos;
    }

    public static List<TransactionDto> userTransaction(BookStatus status, int userId){
        List<Transaction> transactions = transactionRepo.findByStatusAndUserId(status, userId);
        transactionDtos = transactionMapper.toDtos(transactions);
        return transactionDtos;
    }

    public static List<BookDto> searchBook(String keyword){
        List<Book> list = bookRepo.findByKeyword(keyword);
        return bookMapper.toDtos(list);
    }

    public static List<UserDto> searchUser(String keyword){
        List<User> list = userRepo.findByKeyword(keyword);
        return userMapper.toDtos(list);
    }

    public static List<TransactionDto> searchTransaction(String keyword){
        List<Transaction> list = transactionRepo.findByKeyword(keyword);
        return transactionMapper.toDtos(list);
    }

    public static Optional<TransactionDto> searchRequest(String refNo, BookStatus status){
        Optional<Transaction> optional = transactionRepo.findByRefNumber(refNo, status);
        return optional.map(transactionMapper::toDto);
    }

    public static Status requestBorrow(String isbn) {
        Optional<Book> bookOptional = bookRepo.findByISBN(isbn);
        if(bookOptional.isEmpty()) return Status.BOOK_NOT_FOUND;

        Book book = bookOptional.get();
        if(!bookMapper.toDto(book).isAvailable()) return Status.BOOK_UNAVAILABLE;
        Optional<Transaction> transOptional = transactionRepo.findByBookIdAndUserId(book.getId(), user.getId());

        if(transOptional.isPresent()) {
            Transaction transaction = transOptional.get();
            if (Objects.equals(BookStatus.REQUESTED.code, transaction.getStatus()))
                return Status.DUPLICATE_BOOK_REQUEST;
            else if (Objects.equals(BookStatus.BORROWED.code, transaction.getStatus()))
                return Status.UNRETURNED_BOOK;
        }

        Transaction transaction = Transaction.builder()
                .book(Book.builder().id(book.getId()).build())
                .user(User.builder().id(user.getId()).build()).build();
        transactionRepo.insert(transaction);

        return Status.SUCCESS;
    }

    public static Status approval(String refNo){
        Optional<Transaction> optional = transactionRepo.findByRefNumber(refNo, BookStatus.REQUESTED);
        if(optional.isEmpty()) return Status.REQUESTED_BOOK_NOT_FOUND;

        Transaction transaction = optional.get();
        transactionRepo.approval(refNo, BookStatus.BORROWED);
        bookRepo.updateQuantity(transaction.getBook().getId(), transaction.getBook().getQuantity() - 1);
        return Status.SUCCESS;
    }

    public static Status returnBook(String refNo){
        Optional<Transaction> optional = transactionRepo.findByRefNumber(refNo, BookStatus.BORROWED);
        if(optional.isEmpty()) return Status.BORROWED_BOOK_NOT_FOUND;

        Transaction transaction = optional.get();
        transactionRepo.approval(refNo, BookStatus.RETURNED);
        bookRepo.updateQuantity(transaction.getBook().getId(), transaction.getBook().getQuantity() + 1);
        return Status.SUCCESS;
    }

    public static <T extends Dto> State pagination(List<T> list, boolean user){
        if(!list.isEmpty()) {
            int listSize = list.size();
            List<List<T>> pages = IntStream.iterate(0, i -> i < listSize, i -> i + Utility.pagLimit)
                    .mapToObj(i -> list.stream().skip(i).limit(Utility.pagLimit).toList()).toList();

            int pageNo = 0, max;
            Page page = Page.NEXT;

            while (true){
                pages.get(pageNo).forEach(dto -> {
                    if(user) System.out.println("\n" + dto.userPagination());
                    else System.out.println("\n" + dto.adminPagination());
                });

                if(pages.size() == 1) break;

                max = 0;
                if(pageNo == 0 ){
                    System.out.println("1. Next");
                    page = Page.NEXT;
                    max = 1;
                }

                if(pageNo > 0 && pageNo < pages.size()-1) {
                    System.out.println("1. Prev");
                    System.out.println("2. Next");
                    page = Page.NEXT_PREV;
                    max = 2;
                }

                if (pageNo == pages.size()-1) {
                    System.out.println("1. Prev");
                    page = Page.PREV;
                    max = 1;
                }

                choice = scanChoice(max);
                if(choice == 1){
                    if(Objects.equals(Page.NEXT, page))
                        pageNo += 1;
                    else if (Objects.equals(Page.PREV, page))
                        pageNo -= 1;
                    else
                        pageNo -= 1;
                }else if(choice == 2){ pageNo += 1;
                }else if(choice == State.RESTART.getCode())
                    break;

            }

        }

        return State.RESTART;
    }

}
