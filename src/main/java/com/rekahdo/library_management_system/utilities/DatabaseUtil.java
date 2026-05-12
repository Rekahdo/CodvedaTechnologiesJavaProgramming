package com.rekahdo.library_management_system.utilities;

import org.flywaydb.core.Flyway;

import java.sql.*;

public class DatabaseUtil {

    private static final String PROTOCOL = "jdbc";
    private static final String SUB_PROTOCOL = "mysql";
    private static final String HOSTNAME = "localhost";
    private static final Integer EXTERNAL_PORT = 9000;
    private static final String SCHEMA = "library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "db_pass";
    private static final String DB_URL = "%s:%s://%s:%d/%s"
            .formatted(PROTOCOL, SUB_PROTOCOL, HOSTNAME, EXTERNAL_PORT, SCHEMA);

    private DatabaseUtil(){
        throw new UnsupportedOperationException("This is a Utility Class");
    }

    public static void migrateDb() {
        Flyway flyway = Flyway.configure().dataSource(DB_URL, USER, PASSWORD).load();
        System.out.println("Starting database migration...".toUpperCase());
        flyway.migrate();
        System.out.println("Migration complete! Application is running...".toUpperCase());
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, USER, PASSWORD);
    }

    public static void closeConnections(Connection conn, Statement stmt, ResultSet rs){
        try {
            if(conn != null) conn.close();
            if(stmt != null) stmt.close();
            if(rs != null) rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
