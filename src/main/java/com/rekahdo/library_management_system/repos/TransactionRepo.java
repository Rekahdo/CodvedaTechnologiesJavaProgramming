package com.rekahdo.library_management_system.repos;

import com.rekahdo.library_management_system.entities.Transaction;
import com.rekahdo.library_management_system.enums.BookStatus;
import com.rekahdo.library_management_system.exceptions.ResourceNotFoundException;
import com.rekahdo.library_management_system.mappers.TransactionMapper;
import com.rekahdo.library_management_system.utilities.DatabaseUtil;
import com.rekahdo.library_management_system.utilities.GenUtil;
import lombok.Getter;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class TransactionRepo implements Repository<Transaction, Integer> {

    @Getter
    public enum Column {
        ID(0, "id"),
        BOOK_ID(1, "book_id"),
        REF_NO(2, "ref_no"),
        USER_ID(3, "user_id"),
        STATUS(4, "status"),
        ISSUE_DATE(5, "issue_date"),
        RETURN_DATE(6, "return_date");

        private final int index;
        private final String value;

        Column(int index, String value) {
            this.index = index;
            this.value = value;
        }
    }

    public final static String TABLE = "transactions";
    private static TransactionRepo instance;
    private static int index;
    private static String joins = "SELECT * FROM %s t LEFT JOIN %s b ON b.%s = t.%s LEFT JOIN %s u ON u.%s = t.%s"
            .formatted(TABLE, BookRepo.TABLE, BookRepo.Column.ID.getValue(), Column.BOOK_ID.value, UserRepo.TABLE,
                    UserRepo.Column.ID.getValue(), Column.USER_ID.value);

    private TransactionRepo(){}

    public static TransactionRepo getInstance(){
        if(instance == null) instance = new TransactionRepo();
        return instance;
    }

    @Override
    public void insert(Transaction entity) {
        String insert = ("INSERT INTO %s (%s, %s, %s) VALUES (?, ?, ?)")
                .formatted(TABLE, Column.REF_NO.value, Column.BOOK_ID.value, Column.USER_ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(insert)){
            int bookId = entity.getBook().getId();
            int userId = entity.getUser().getId();
            statement.setString(++index, GenUtil.refNo(bookId, userId));
            statement.setInt(++index, bookId);
            statement.setInt(++index, userId);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Transaction> findAll() {
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement statement = conn.prepareStatement(joins);
             ResultSet result = statement.executeQuery()){

            return TransactionMapper.getInstance().toEntities(result);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Transaction> findById(Integer id) {
        String select = "%s WHERE t.%s = ?".formatted(joins, Column.ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setInt(++index, id);

            ResultSet result = statement.executeQuery();
            if(result.next())
                return TransactionMapper.getInstance().toEntity(result);
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(Transaction entity) {
        Transaction transaction = TransactionMapper.getInstance().updateEntity(entity, findById(entity.getId()));
        if(transaction.getId() == 0) throw new ResourceNotFoundException(0);

        String update = "UPDATE %s SET %s = ?, %s = ? WHERE %s = ?".formatted(TABLE,
                Column.STATUS.value, Column.RETURN_DATE.value, Column.ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(update);){
            statement.setInt(++index, transaction.getBook().getId());
            statement.setInt(++index, transaction.getUser().getId());
            statement.setString(++index, transaction.getStatus());
            statement.setObject(++index, transaction.getReturnDate());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(Integer id) {
        String delete = "DELETE FROM %s WHERE %s = ?".formatted(TABLE, Column.ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(delete)){
            statement.setInt(++index, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ===========================================================================================================
    // ===========================================================================================================

    public List<Transaction> findByKeyword(String keyword) {
        String select = "%s WHERE t.%s = ? OR t.%s = ? OR t.%s = ?"
                .formatted(joins, Column.ID.value, Column.REF_NO.value, Column.STATUS.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setString(++index, keyword);
            statement.setString(++index, keyword);

            BookStatus status = BookStatus.findByName(keyword);
            statement.setString(++index, status == null ? "" : status.code);

            ResultSet result = statement.executeQuery();
            return TransactionMapper.getInstance().toEntities(result);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Transaction> findByStatus(BookStatus status) {
        String select = "%s WHERE t.%s = ?".formatted(joins, Column.STATUS.value);

        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setString(1, status.code);

            ResultSet result = statement.executeQuery();
            return TransactionMapper.getInstance().toEntities(result);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Transaction> findByRefNumber(String refNo, BookStatus status) {
        String select = "%s WHERE t.%s = ? AND t.%s = ?"
                .formatted(joins, Column.REF_NO.value, Column.STATUS.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setString(++index, refNo);
            statement.setString(++index, status.code);

            ResultSet result = statement.executeQuery();
            if(result.next()) return TransactionMapper.getInstance().toEntity(result);
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Transaction> findByStatusAndUserId(BookStatus status, int userId) {
        String select = "%s WHERE t.%s = ? AND t.%s = ?"
                .formatted(joins, Column.STATUS.value, Column.USER_ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setString(++index, status.code);
            statement.setInt(++index, userId);

            ResultSet result = statement.executeQuery();
            return TransactionMapper.getInstance().toEntities(result);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Optional<Transaction> findByBookIdAndUserId(int bookId, int userId) {
        String select = "%s WHERE t.%s = ? AND t.%s = ?"
                .formatted(joins, Column.BOOK_ID.value, Column.USER_ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setInt(++index, bookId);
            statement.setInt(++index, userId);

            ResultSet result = statement.executeQuery();
            if(result.next()) return TransactionMapper.getInstance().toEntity(result);
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void approval(String refNo, BookStatus status) {

        String update = "UPDATE %s SET %s = ?%s WHERE %s = ?".formatted(TABLE,
                Column.STATUS.value,
                Objects.equals(BookStatus.RETURNED, status) ? ", %s = ?".formatted(Column.RETURN_DATE.value) : "",
                Column.REF_NO.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(update);){
            statement.setString(++index, status.code);

            if(Objects.equals(BookStatus.RETURNED, status))
                statement.setObject(++index, LocalDateTime.now());

            statement.setString(++index, refNo);

            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
