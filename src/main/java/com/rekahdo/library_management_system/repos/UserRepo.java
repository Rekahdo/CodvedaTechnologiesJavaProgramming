package com.rekahdo.library_management_system.repos;

import com.rekahdo.library_management_system.entities.User;
import com.rekahdo.library_management_system.exceptions.ResourceNotFoundException;
import com.rekahdo.library_management_system.mappers.UserMapper;
import com.rekahdo.library_management_system.utilities.DatabaseUtil;
import com.rekahdo.library_management_system.utilities.PasswordUtil;
import lombok.Getter;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class UserRepo implements Repository<User, Integer> {

    @Getter
    public enum Column {
        ID(0, "id"),
        USERNAME(1, "username"),
        PASSWORD(2, "password"),
        EMAIL(3, "email"),
        PHONE(4, "phone"),
        CREATED_AT(5, "created_at");

        private final int index;
        private final String value;

        Column(int index, String value) {
            this.index = index;
            this.value = value;
        }
    }

    public final static String TABLE = "users";
    private static UserRepo instance;
    private static int index;

    private UserRepo(){}

    public static UserRepo getInstance(){
        if(instance == null) instance = new UserRepo();
        return instance;
    }

    @Override
    public void insert(User entity) {
        String insert = ("INSERT INTO %s (%s, %s, %s, %s) VALUES (?, ?, ?, ?)")
                .formatted(TABLE, Column.USERNAME.value, Column.PASSWORD.value, Column.EMAIL.value, Column.PHONE.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(insert)){
            statement.setString(++index, entity.getUsername().trim());
            statement.setString(++index, PasswordUtil.hash(entity.getPassword().trim()));
            statement.setString(++index, entity.getEmail().trim());
            statement.setString(++index, entity.getPhone().trim());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<User> findAll() {
        String select = "SELECT * FROM %s".formatted(TABLE);

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement statement = conn.prepareStatement(select);
             ResultSet result = statement.executeQuery()){

            return UserMapper.getInstance().toEntities(result);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<User> findById(Integer id) {
        String select = "SELECT * FROM %s WHERE %s = ?".formatted(TABLE, Column.ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setInt(++index, id);

            ResultSet result = statement.executeQuery();
            if(result.next()) return UserMapper.getInstance().toEntity(result);
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(User entity) {
        User user = UserMapper.getInstance().updateEntity(entity, findById(entity.getId()));
        if(user.getId() == 0) throw new ResourceNotFoundException(0);

        String update = "UPDATE %s SET %s = ?, %s = ?, %s = ?, %s = ? WHERE %s = ?".formatted(TABLE,
                Column.USERNAME.value, Column.PASSWORD.value, Column.EMAIL.value, Column.PHONE.value, Column.ID.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(update);){
            statement.setString(++index, user.getUsername().trim());
            statement.setString(++index, PasswordUtil.hash(user.getPassword().trim()));
            statement.setString(++index, user.getEmail().trim());
            statement.setString(++index, user.getPhone().trim());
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

    public Optional<User> findByUsername(String username) {
        String select = "SELECT * FROM %s WHERE %s = ?".formatted(TABLE, Column.USERNAME.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setString(++index, username);

            ResultSet result = statement.executeQuery();
            if(result.next()) return UserMapper.getInstance().toEntity(result);
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<User> findByKeyword(String keyword) {
        String select = "SELECT * FROM %s WHERE %s = ? OR %s LIKE ? OR %s LIKE ?"
                .formatted(TABLE, Column.ID.value, Column.USERNAME.value, Column.EMAIL.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setString(++index, keyword);
            statement.setString(++index, keyword);
            statement.setString(++index, keyword);

            ResultSet result = statement.executeQuery();
            return UserMapper.getInstance().toEntities(result);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean existsByEmail(String email) {
        String select = "SELECT EXISTS(SELECT 1 FROM %s WHERE %s = ?)".formatted(TABLE, Column.EMAIL.value);

        index = 0;
        try(Connection conn = DatabaseUtil.getConnection();
            PreparedStatement statement = conn.prepareStatement(select)) {
            statement.setString(++index, email);

            ResultSet result = statement.executeQuery();
            return result.next() && result.getBoolean(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
