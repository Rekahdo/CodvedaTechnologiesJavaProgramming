package com.rekahdo.library_management_system.repos;

import com.rekahdo.library_management_system.entities.Book;
import com.rekahdo.library_management_system.exceptions.ResourceNotFoundException;
import com.rekahdo.library_management_system.mappers.BookMapper;
import com.rekahdo.library_management_system.utilities.DatabaseUtil;
import lombok.Getter;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class BookRepo implements Repository<Book, Integer> {

    @Getter
    public enum Column {
        ID(0, "id"),
        TITLE(1, "title"),
        AUTHOR(2, "author"),
        QUANTITY(3, "quantity"),
        ISBN(4, "isbn");

        private final int index;
        private final String value;

        Column(int index, String value) {
            this.index = index;
            this.value = value;
        }
    }

    public final static String TABLE = "books";
    private static BookRepo instance;
    private static int index;

    private BookRepo(){}

    public static BookRepo getInstance(){
        if(instance == null) instance = new BookRepo();
        return instance;
    }

    @Override
    public void insert(Book entity){
        String insert = ("INSERT INTO %s (%s, %s, %s, %s) VALUES (?, ?, ?, ?)")
                .formatted(TABLE, Column.TITLE.value, Column.AUTHOR.value, Column.QUANTITY.value, Column.ISBN.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(insert)){
            statement.setString(++index, entity.getTitle());
            statement.setString(++index, entity.getAuthor());
            statement.setInt(++index, entity.getQuantity());
            statement.setString(++index, entity.getIsbn());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Book> findAll() {
        String select = "SELECT * FROM %s".formatted(TABLE);

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement statement = conn.prepareStatement(select);
             ResultSet result = statement.executeQuery()){

            return BookMapper.getInstance().toEntities(result);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Book> findById(Integer id) {
        String select = "SELECT * FROM %s WHERE %s = ?".formatted(TABLE, Column.ID.value);

        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setInt(1, id);

            ResultSet result = statement.executeQuery();
            if(result.next())
                return BookMapper.getInstance().toEntity(result);
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Book entity) {
        Book book = BookMapper.getInstance().updateEntity(entity, findById(entity.getId()));
        if(book.getId() == 0) throw new ResourceNotFoundException(0);

        String update = "UPDATE %s SET %s = ?, %s = ?, %s = ?, %s = ? WHERE %s = ?".formatted(TABLE,
                Column.TITLE.value, Column.AUTHOR.value, Column.QUANTITY.value, Column.ISBN.value, Column.ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(update);){
            statement.setString(++index, book.getTitle());
            statement.setString(++index, book.getAuthor());
            statement.setInt(++index, book.getQuantity());
            statement.setString(++index, book.getIsbn());
            statement.setInt(++index, book.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(Integer id) {
        String delete = "DELETE FROM %s WHERE %s = ?".formatted(TABLE, Column.ID.value);

        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(delete)){
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ===========================================================================================================
    // ===========================================================================================================

    public List<Book> findByKeyword(String keyword) {
        String select = "SELECT * FROM %s WHERE %s = ? OR %s = ? OR MATCH(%s, %s) AGAINST(? IN NATURAL LANGUAGE MODE)"
                .formatted(TABLE, Column.ID.value, Column.ISBN.value, Column.TITLE.value, Column.AUTHOR.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setString(++index, keyword);
            statement.setString(++index, keyword);
            statement.setString(++index, keyword);

            ResultSet result = statement.executeQuery();
            return BookMapper.getInstance().toEntities(result);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Book> findByISBN(String isbn) {
        String select = "SELECT * FROM %s WHERE %s = ?".formatted(TABLE, Column.ISBN.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setString(++index, isbn);

            ResultSet result = statement.executeQuery();
            if(result.next()) return BookMapper.getInstance().toEntity(result);
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateQuantity(int bookId, int quantity) {
        String update = "UPDATE %s SET %s = ? WHERE %s = ?"
                .formatted(TABLE, Column.QUANTITY.value, Column.ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(update);){
            statement.setInt(++index, quantity);
            statement.setInt(++index, bookId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}