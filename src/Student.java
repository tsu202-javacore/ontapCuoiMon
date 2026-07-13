import java.sql.*;

public class Student {
    // Viết hàm để lấy tất cả sinh viên từ Mysql
    public void get_all_student() {
        Connection con = ConnectionDB.openConnection();
        String sql = "{call get_all_student()}";
        ResultSet rs = null;
        try {
            CallableStatement call = con.prepareCall(sql);

            rs = call.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("student_id") + " | " + rs.getString("full_name") + " | " + rs.getDate("birth_date") + " | " + rs.getString("email"));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(con);
        }
    }
    // Viết hàm để thêm sinh viên vào
    public void create_student(String new_name,String new_date,String new_email,String new_add,String new_major,double new_gpa) {
        Connection con = ConnectionDB.openConnection();
        String sql = "{call create_student(?, ?, ?, ?, ?, ?)}";
        try {
            CallableStatement call = con.prepareCall(sql);

            call.setString(1, new_name);
            call.setDate(2, Date.valueOf(new_date));
            call.setString(3, new_email);
            call.setString(4, new_add);
            call.setString(5, new_major);
            call.setDouble(6, new_gpa);
            // Thực thi
            call.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(con);
        }
    }
    // Viết hàm để lấy thông tin sinh viên theo id
    public void search_student(int id_search) {
        Connection con = ConnectionDB.openConnection();
        String sql = "{call find_student(?)}";
        ResultSet rs = null;
        try {

            CallableStatement call = con.prepareCall(sql);
            call.setInt(1, id_search);
            rs = call.executeQuery();
            boolean flag = false;
            while (rs.next()) {
                flag = true;
                System.out.println(rs.getInt("student_id") + " | " + rs.getString("full_name") + " | " + rs.getDate("birth_date") + " | " + rs.getString("email"));
            }

            if (!flag) {
                System.out.println("Không tìm thấy sinh viên có id: " + id_search);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(con);
        }
    }

    // 4. Cập nhật thông tin sinh viên.
    public void update_student(int id_search, String new_name,String new_date,String new_email,String new_add,String new_major,double new_gpa) {
        Connection con = ConnectionDB.openConnection();
        String sql = "{call update_student(?,?,?,?,?,?,?)}";
        try {

            CallableStatement call = con.prepareCall(sql);
            call.setInt(1, id_search);
            call.setString(2, new_name);
            call.setDate(3, Date.valueOf(new_date));
            call.setString(4, new_email);
            call.setString(5, new_add);
            call.setString(6, new_major);
            call.setDouble(7, new_gpa);

            call.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(con);
        }
    }
}
