import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String choice;
        Scanner sc = new Scanner(System.in);
        Student student = new Student();
        while (true) {
            System.out.println("===============Menu==============");
            System.out.println("1. Lấy danh sách tất cả sinh viên.");
            System.out.println("2. Thêm mới một sinh viên.");
            System.out.println("3. Lấy thông tin sinh viên theo student_id.");
            System.out.println("4. Cập nhật thông tin sinh viên.");
            System.out.println("5. Xóa sinh viên.");
            System.out.println("6. Tìm kiếm sinh viên theo full_name (Tìm gần đúng).");
            System.out.println("7. Thoát chương trình");

            System.out.println("Hãy nhập vào lựa chọn của bạn: ");
            choice = sc.nextLine();
            switch (choice) {
                case "1":
                    student.get_all_student();
                    break;
                case "2":
                    System.out.println("Nhập vào tên sinh viên: "); String name = sc.nextLine();
                    System.out.println("Nhập vào ngày sinh sinh viên: "); String date = sc.nextLine();
                    System.out.println("Nhập vào email sinh viên: "); String email = sc.nextLine();
                    System.out.println("Nhập vào địa chỉ sinh viên: "); String address = sc.nextLine();
                    System.out.println("Nhập vào chuyên ngành sinh viên: "); String major = sc.nextLine();
                    System.out.println("Nhập vào GPA sinh viên: "); double gpa = sc.nextDouble();
                    student.create_student(name, date, email, address, major, gpa);
                    break;
                case "3":
                    System.out.println("Nhập vào id cần tìm: "); int id_search = sc.nextInt();
                    student.search_student(id_search);
                    break;
                case "4":
                    System.out.println("Nhập vào id cần cập nhật: "); int id_update = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Nhập vào tên sinh viên: "); String new_name = sc.nextLine();
                    System.out.println("Nhập vào ngày sinh sinh viên: "); String new_date = sc.nextLine();
                    System.out.println("Nhập vào email sinh viên: "); String new_email = sc.nextLine();
                    System.out.println("Nhập vào địa chỉ sinh viên: "); String new_address = sc.nextLine();
                    System.out.println("Nhập vào chuyên ngành sinh viên: "); String new_major = sc.nextLine();
                    System.out.println("Nhập vào GPA sinh viên: "); double new_gpa = sc.nextDouble();
                    student.update_student(id_update, new_name, new_date, new_email, new_address, new_major, new_gpa);
                    break;
                case "5":
                    break;
                case "6":
                    break;
                case "7":
                    System.exit(1);
                default:
                    System.out.println("Lựa chọn của bạn không hợp lệ!");
            }
        }
    }
}