package Session08.b5;

import java.util.Scanner;

public class Student {
    private int id;
    private String name;
    private double gpa;
    //static
    public static int countStudent = 0;
    //final
    final double SCORE_FACTOR = 0.25;    //em khong biet thag nay cho de lam gi

    //constructor
    public Student() {
        countStudent++;
    }
    public Student(int id, String name, double gpa) {
        this();
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }
    //Methods

    //them get id, de ti sort theo id sinh vien
    public int getId() {
        return id;
    }
    //cac phuong thuc theo yeu cau
    public void input(int id,Scanner sc) {    //truong hop id=-1 thi thoat
        this.id = id;
        System.out.print("Nhập tên: ");
        name= sc.nextLine();
        System.out.print("Nhập gpa: ");
        gpa = Double.parseDouble(sc.nextLine());
    }
    public void print() {
        System.out.println("ID: "+id);
        System.out.println("Tên: "+name);
        System.out.printf("GPA: %.2f\n",gpa);
    }
    public double getGpa() {
        return gpa;
    }
    public static int getTotalStudent() {
        return countStudent;
    }
}



