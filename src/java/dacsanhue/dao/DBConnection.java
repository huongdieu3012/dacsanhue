package dacsanhue.dao;
import java.sql.*;
/** Ket noi MySQL bang JDBC. Sua USER/PASS cho dung may cua ban. */
public class DBConnection {
 private static final String URL="jdbc:mysql://localhost:3306/dac_san_hue?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Ho_Chi_Minh";
 private static final String USER="root";
 private static final String PASS=""; // XAMPP mac dinh de trong; MySQL cai rieng thi dien mat khau cua ban
 public static Connection getConnection() throws Exception {
  Class.forName("com.mysql.cj.jdbc.Driver");
  return DriverManager.getConnection(URL,USER,PASS);
 }
}