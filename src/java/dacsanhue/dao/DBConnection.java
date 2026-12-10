package dacsanhue.dao;
import java.sql.*;
/** Ket noi MySQL bang JDBC.
 * Chay tren may: dung XAMPP mac dinh (root, khong mat khau).
 * Chay tren hosting: doc bien moi truong DB_URL, DB_USER, DB_PASS. */
public class DBConnection {
 private static String env(String key,String def){
  String v=System.getenv(key); return (v==null||v.isBlank())?def:v; }
 private static final String URL=env("DB_URL",
  "jdbc:mysql://localhost:3306/dac_san_hue?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Ho_Chi_Minh");
 private static final String USER=env("DB_USER","root");
 private static final String PASS=env("DB_PASS","");
 public static Connection getConnection() throws Exception {
  Class.forName("com.mysql.cj.jdbc.Driver");
  return DriverManager.getConnection(URL,USER,PASS);
 }
}
