package com.devops.app;
import java.sql.*;
public class DBUtil {
 public static Connection getConnection() throws Exception {
  return DriverManager.getConnection(
   System.getenv("DB_URL"),
   System.getenv("DB_USER"),
   System.getenv("DB_PASS"));
 }
}