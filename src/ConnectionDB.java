import com.mysql.cj.jdbc.Driver;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Chỉ đang viết file để cấu hình kết nối tới Mysql
public class ConnectionDB {
    // Phương thức dùng để open kết nối Mysql
    public static Connection openConnection() {
        Connection connection = null;
        // Truyền đường dẫn Driver cho kết nối
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_student_management?createDatabaseIfNotExist=true", "root", "123456");
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return connection;
    }
    // Phương thức dùng để close kết nối Mysql
    public static void closeConnection(Connection connection) {
        try {
            if (connection != null) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        Connection connection = openConnection();
        System.out.println("Ket noi thanh cong");
        ConnectionDB.closeConnection(connection);
    }
}
