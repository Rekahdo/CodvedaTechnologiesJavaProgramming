package com.rekahdo.library_management_system.mappers;

import com.rekahdo.library_management_system.dtos.BookDto;
import com.rekahdo.library_management_system.entities.Book;
import com.rekahdo.library_management_system.repos.BookRepo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookMapper implements Mapper<Book, BookDto> {

    private static BookMapper instance;

    private BookMapper(){}

    public static BookMapper getInstance(){
        if(instance == null) instance = new BookMapper();
        return instance;
    }

    @Override
    public BookDto toDto(Book entity){
        return BookDto.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .author(entity.getAuthor())
                .quantity(entity.getQuantity())
                .available(entity.getQuantity()>0)
                .isbn(entity.getIsbn()).build();
    }

    @Override
    public Optional<Book> toEntity(BookDto dto){
        if(dto == null) return Optional.empty();

        return Optional.of(Book.builder()
                .id(dto.getId())
                .title(dto.getTitle())
                .author(dto.getAuthor())
                .quantity(dto.getQuantity())
                .isbn(dto.getIsbn()).build());
    }

    @Override
    public Optional<Book> toEntity(ResultSet rs) throws SQLException {
        return Optional.of(Book.builder()
                .id(rs.getInt(BookRepo.Column.ID.getValue()))
                .title(rs.getString(BookRepo.Column.TITLE.getValue()))
                .author(rs.getString(BookRepo.Column.AUTHOR.getValue()))
                .quantity(rs.getInt(BookRepo.Column.QUANTITY.getValue()))
                .isbn(rs.getString(BookRepo.Column.ISBN.getValue())).build());
    }

    @Override
    public Book updateEntity(Book source, Book target) {
        target.setTitle(source.getTitle() == null || source.getTitle().equalsIgnoreCase("na") ? target.getTitle() : source.getTitle());
        target.setAuthor(source.getAuthor() == null || source.getAuthor().equalsIgnoreCase("na") ? target.getAuthor() : source.getAuthor());
        target.setQuantity(source.getQuantity() == 0 ? target.getQuantity() : source.getQuantity());
        target.setIsbn(source.getIsbn() == null || source.getIsbn().equalsIgnoreCase("na") ? target.getIsbn() : source.getIsbn());
        return target;
    }

    @Override
    public Book updateEntity(Book source, Optional<Book> target) {
        if(target.isEmpty()) {
            source.setId(0);
            return source;
        }
        return updateEntity(source, target.get());
    }

    @Override
    public List<BookDto> toDtos(List<Book> books) {
        return books.stream().map(BookMapper.instance::toDto).toList();
    }

    @Override
    public List<Book> toEntities(ResultSet rs) throws SQLException {
        List<Book> books = new ArrayList<>();
        while (rs.next()) books.add(toEntity(rs).orElse(null));
        return books;
    }

}
