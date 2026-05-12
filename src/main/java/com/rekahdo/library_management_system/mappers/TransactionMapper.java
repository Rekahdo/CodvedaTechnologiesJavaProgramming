package com.rekahdo.library_management_system.mappers;

import com.rekahdo.library_management_system.entities.Book;
import com.rekahdo.library_management_system.entities.User;
import com.rekahdo.library_management_system.enums.BookStatus;
import com.rekahdo.library_management_system.dtos.TransactionDto;
import com.rekahdo.library_management_system.entities.Transaction;
import com.rekahdo.library_management_system.repos.BookRepo;
import com.rekahdo.library_management_system.repos.TransactionRepo;
import com.rekahdo.library_management_system.repos.UserRepo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransactionMapper implements Mapper<Transaction, TransactionDto> {

    private static TransactionMapper instance;

    private TransactionMapper(){}

    public static TransactionMapper getInstance() {
        if(instance == null) instance = new TransactionMapper();
        return instance;
    }

    @Override
    public TransactionDto toDto(Transaction entity){
        return TransactionDto.builder()
                .id(entity.getId())
                .refNo(entity.getRefNo())
                .book(BookMapper.getInstance().toDto(entity.getBook()))
                .user(UserMapper.getInstance().toDto(entity.getUser()))
                .status(BookStatus.findById(entity.getStatus()))
                .issueDate(entity.getIssueDate())
                .returnDate(entity.getReturnDate())
                .returned(entity.getReturnDate() != null).build();

    }

    @Override
    public Optional<Transaction> toEntity(TransactionDto dto){
        if(dto == null) return Optional.empty();

        return Optional.of(Transaction.builder()
                .id(dto.getId())
                .refNo(dto.getRefNo())
                .status(dto.getStatus().code)
                .issueDate(dto.getIssueDate())
                .returnDate(dto.getReturnDate()).build());

    }

    @Override
    public Optional<Transaction> toEntity(ResultSet rs) throws SQLException {
        return Optional.of(Transaction.builder()
                .id(rs.getInt(TransactionRepo.Column.ID.name()))
                .refNo(rs.getString(TransactionRepo.Column.REF_NO.name()))
                .book(Book.builder()
                        .id(rs.getInt(TransactionRepo.Column.BOOK_ID.getValue()))
                        .title(rs.getString(BookRepo.Column.TITLE.getValue()))
                        .author(rs.getString(BookRepo.Column.AUTHOR.getValue()))
                        .quantity(rs.getInt(BookRepo.Column.QUANTITY.getValue()))
                        .isbn(rs.getString(BookRepo.Column.ISBN.getValue())).build()
                )
                .user(User.builder()
                        .id(rs.getInt(TransactionRepo.Column.USER_ID.getValue()))
                        .username(rs.getString(UserRepo.Column.USERNAME.getValue()))
                        .email(rs.getString(UserRepo.Column.EMAIL.getValue()))
                        .phone(rs.getString(UserRepo.Column.PHONE.getValue())).build()
                )
                .status(rs.getString(TransactionRepo.Column.STATUS.name()))
                .issueDate(rs.getObject(TransactionRepo.Column.ISSUE_DATE.name(), LocalDateTime.class))
                .returnDate(rs.getObject(TransactionRepo.Column.RETURN_DATE.name(), LocalDateTime.class)).build());
    }

    @Override
    public Transaction updateEntity(Transaction source, Transaction target) {
        target.setStatus(source.getStatus().isBlank() ? target.getStatus() : source.getStatus());
        target.setReturnDate(source.getReturnDate() == null ? target.getReturnDate() : source.getReturnDate());
        return target;
    }

    @Override
    public Transaction updateEntity(Transaction source, Optional<Transaction> target) {
        if(target.isEmpty()) {
            source.setId(0);
            return source;
        }
        return updateEntity(source, target.get());
    }

    @Override
    public List<TransactionDto> toDtos(List<Transaction> transactions){
        return transactions.stream().map(TransactionMapper.instance::toDto).toList();
    }

    @Override
    public List<Transaction> toEntities(ResultSet rs) throws SQLException {
        List<Transaction> transactions = new ArrayList<>();
        while (rs.next()) transactions.add(toEntity(rs).orElse(null));

        return transactions;
    }

}
