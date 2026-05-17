package Session08.b5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static String InEnd = "-----------------------------------------------------------";
    static int choice;
    static ArrayList<Student> danhsachSinhVien = new ArrayList<>();

    public static void menu() {
        System.out.println("===== MENU SINH VIÊN =====");
        System.out.println("1. Nhập danh sách sinh viên");
        System.out.println("2. In danh sách sinh viên");
        System.out.println("3. Tìm sinh viên GPA cao nhất");
        System.out.println("4. In tổng số sinh viên đã tạo");
        System.out.println("0. Thoát");
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void Choice() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                System.out.println("Nhập vào danh sách sinh viên (hoặc nhập ID là -1 để dừng):");
                while (true) {
                    System.out.println("Sinh viên " + (Student.countStudent + 1) + " :");
                    System.out.print("Nhập ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    if (id == -1) {
                        System.out.println("=>Đã thêm danh sách sinh viên thành công");
                        System.out.println(InEnd);
                        break;
                    }
                    Student s = new Student();
                    s.input(id,sc);
                    danhsachSinhVien.add(s);
                }
                break;
            case 2:
                System.out.println(InEnd);
                if (danhsachSinhVien.isEmpty()){
                    System.out.println("Danh sách sinh viên đang trống!");
                }
                else {
                    //sort theo id
                    danhsachSinhVien.sort((s1,s2)->Integer.compare(s1.getId(),s2.getId()));
                    System.out.println("Danh sách sinh viên (Sắp xếp theo ID):");
                    for (Student s : danhsachSinhVien) {
                        s.print();
                    }
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                if (danhsachSinhVien.isEmpty()){
                    System.out.println("Danh sách sinh viên đang trống!");
                }
                else {
                    //lay sinh vien dau tien lam moc
                    Student maxGPASudent=danhsachSinhVien.getFirst();
                    for (Student s : danhsachSinhVien) {
                        if (s.getGpa()>maxGPASudent.getGpa()) {
                            maxGPASudent=s;
                        }
                    }
                    System.out.println("Sinh viên có GPA cao nhất là:");
                    maxGPASudent.print();
                }
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                System.out.println("Tổng số sinh viên đã tạo: "+Student.getTotalStudent());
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
