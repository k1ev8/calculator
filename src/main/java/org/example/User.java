package org.example;
import java.sql.*;
import static org.example.DataBase.connect;

public class User {
    public static int YesOrNo;


    public static void addUser(String login, int password) throws SQLException {
        String sql = "INSERT INTO users (login, password) VALUES (?, ?)";

        try (Connection conn = connect();
        PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, login);
            pstmt.setString(2, String.valueOf(password));

            int rowsInserted = pstmt.executeUpdate();

            if (rowsInserted > 0) {
                System.out.println("add");
            }
        }catch (SQLException e ){
            System.err.println("No");
        }
    }

    public static boolean login(String login, int password) {
        String sql = "SELECT * FROM users WHERE login = ? AND password = ?";

        try (Connection conn = connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, login);
            pstmt.setString(2, String.valueOf(password));

            ResultSet rs = pstmt.executeQuery();

            YesOrNo = 1;
            // Если есть хотя бы одна строка — логин и пароль верны
            return rs.next();

        } catch (SQLException e) {
            YesOrNo = 0;
            System.err.println("❌ Ошибка входа: " + e.getMessage());
        }
        return false;
    }
}
