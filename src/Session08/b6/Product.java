package Session08.b6;

import java.util.Scanner;

public class Product {
    //1.Atributes
    private int id;
    private String name;
    private double price;
    //static
    static int AUTO_ID = 1;
    //final
    final String WAREHOUSE_CODE = "KHO-01";

    //2.Constructor
    Product() {
        this.id = AUTO_ID;
        AUTO_ID++;
    }

    Product(String name, double price) {
        this();
        this.name = name;
        this.price = price;
    }

    //3.Methods
    public void input(String name,Scanner sc) {
        this.name = name;
        System.out.print("Nhập giá: ");
        price = Double.parseDouble(sc.nextLine());
    }

    public void print() {
        System.out.println("ID: " + id);
        System.out.println("Tên: " + name);
        System.out.printf("Giá: %.2f VNĐ\n", price);
    }

    public double getPrice() {
        return price;
    }
}
