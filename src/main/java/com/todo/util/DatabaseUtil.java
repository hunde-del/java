package com.todo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseUtil {
    private static final String URL = System.getenv().getOrDefault("TODO_DB_URL", "jdbc:mysql://localhost:3306/todo_management?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
    private static final String USER = System.getenv().getOrDefault("TODO_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("TODO_DB_PASSWORD", "root");

    private DatabaseUtil() { }

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
