package com.workshop;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
  private static final String URL = System.getenv().getOrDefault(
      "WORKSHOP_DB_URL",
      "jdbc:mysql://localhost:3306/workshop_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
  private static final String USERNAME = System.getenv().getOrDefault("WORKSHOP_DB_USERNAME", "root");
  private static final String PASSWORD = System.getenv("WORKSHOP_DB_PASSWORD");

  public static Connection getConnection() throws SQLException {
    if (PASSWORD == null || PASSWORD.isBlank()) {
      throw new SQLException("Set the WORKSHOP_DB_PASSWORD environment variable before connecting.");
    }
    return DriverManager.getConnection(URL, USERNAME, PASSWORD);
  }
}
