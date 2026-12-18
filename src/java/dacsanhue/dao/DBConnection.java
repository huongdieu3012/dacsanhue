package dacsanhue.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static String env(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }

    private static final String URL = env("DB_URL",
            "jdbc:mysql://localhost:3306/dac_san_hue?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Ho_Chi_Minh");
    private static final String USER = env("DB_USER", "root");
    private static final String PASS = env("DB_PASS", "");

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
