package main.session7;

import java.sql.*;
import java.util.Scanner;

public class Demo2 {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/t2507e_jp";
        String user = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        try {
            // Load driver (không bắt buộc nhưng an toàn)
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conn = DriverManager.getConnection(url, user, password)) {

                System.out.print("Nhập tên môn học: ");
                String name = sc.nextLine();

                int hours;
                while (true) {
                    System.out.print("Nhập số tín chỉ: ");
                    try {
                        hours = Integer.parseInt(sc.nextLine());
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Vui lòng nhập số hợp lệ!");
                    }
                }

                String sql = "INSERT INTO subjects(name, hours) VALUES (?, ?)";

                try (PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setString(1, name);
                    ps.setInt(2, hours);

                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        System.out.println("Thêm môn học thành công!");
                    } else {
                        System.out.println("Không thêm được dữ liệu.");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sc.close();
        }
    }
}