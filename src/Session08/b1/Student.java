package Session08.b1;

import Session07.b6.Course;

public class Student {
    //
    private int id;
    private String name;
    private int age;
    //

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    //

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //
    public static void main(String[] args) {
        Student myStudent=new Student(1,"Nguyễn Khắc Thịnh",20);
        System.out.println("ID: "+myStudent.id+", Name: "+myStudent.name+", Age: "+myStudent.age);
    }
}
