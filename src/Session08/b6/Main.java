package Session08.b6;

import Session08.b5.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static String InEnd = "-----------------------------------------------------------";
    static int choice;
    static ArrayList<Product> danhsachSanPham = new ArrayList<>();

    public static void menu() {
        System.out.println("===== MENU SẢN PHẨM =====");
        System.out.println("1. Thêm sản phẩm mới");
        System.out.println("2. In danh sách sản phẩm");
        System.out.println("3. Tìm sản phẩm theo khoảng giá");
        System.out.println("4. Thống kê số sản phẩm đã tạo");
        System.out.println("0. Thoát");
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void Choice() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                System.out.println("Thêm sản phẩm mới (hoặc nhập Stop để dừng):");
                while (true) {
                    System.out.println("Sản phẩm " + (Product.AUTO_ID) + " :");
                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();
                    if (name.equalsIgnoreCase("Stop")) {
                        System.out.println("=>Đã thêm các sản phẩm thành công!");
                        System.out.println(InEnd);
                        break;
                    }
                    Product p = new Product();
                    p.input(name, sc);
                    danhsachSanPham.add(p);
                }
                break;
            case 2:
                System.out.println(InEnd);
                if (danhsachSanPham.isEmpty()) {
                    System.out.println("Danh sách sản phẩm đang trống!");
                } else {
                    System.out.println("Danh sách sản phẩm:");
                    for (Product p : danhsachSanPham) {
                        p.print();
                    }
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                if (danhsachSanPham.isEmpty()) {
                    System.out.println("Danh sách sản phẩm đang trống!");
                } else {
                    boolean flag = false;
                    System.out.println("Nhập vào khoảng giá: ");
                    double minPrice = Double.parseDouble(sc.nextLine());
                    double maxPrice = Double.parseDouble(sc.nextLine());
                    System.out.println("Các sản phẩm trong khoảng giá từ " + minPrice + " VNĐ đến " + maxPrice + " VNĐ:");
                    for (Product p : danhsachSanPham) {
                        if (p.getPrice() >= minPrice && p.getPrice() <= maxPrice) {
                            flag = true;
                            p.print();
                        }
                    }
                    if (!flag) {
                        System.out.println("Không tìm thấy!");
                    }
                }
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                System.out.println("Tổng số sản phẩm đã tạo: " + (Product.AUTO_ID - 1));
                System.out.println(InEnd);
                break;
            case 0:
                System.out.println(InEnd);
                System.out.println("Tạm biệt !");
                System.out.println(InEnd);
                System.exit(0);
            default:
                System.out.println(InEnd);
                System.out.println("Chỉ được lựa chọn từ 0-4, vui lòng thử lại!");
                System.out.println(InEnd);
                break;
        }
    }

    public static void main(String[] args) {
        while (true) {
            menu();
            Choice();
        }
    }
}
