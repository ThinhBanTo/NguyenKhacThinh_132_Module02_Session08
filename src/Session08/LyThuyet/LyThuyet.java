package Session08.LyThuyet;

public class LyThuyet {
    /* THIS:
    1. Doi_tuong.thuoc_tinh --> this.thuoc_tinh=thuoc_tinh
    (this thay cho đối tượng, Giúp 1 cái tên vừa
    Dùng làm biến thuộc tính, vừa làm biến tham số)
    vd: this.age=age (int age truyền vào là tham số)

    2.Lồng Constructor tổng vào nhiều Constructor phụ: (Constructor chaining)
    vd:
    public Student(int id, String name, int age, String email)   -- Constructor (tổng)
    -->
    public Student(int id,String name){
    this (id,name,0,"chua khoi tao")   --> phải để ở đầu
    code....

    public Student (int id)
    this (id, "chưa tạo",0,"chưa tạo")

    3.Methods Chaining (gọi class trong method --> nối chuỗi)
    vd:
    Class CalcX(int x) {
        CalcX cong (int a) {cong.x+=a; return this}
        .....tru

    4.Truyen lam tham so lop khac
    printData(this)
     */

    /*
    SUPER:
    goi den cac thuoc tinh lop cha
    vd1:
    Class Cat(String color){
        super(name,age)--> truy van den cac thuoc tinh lop cha de truyen vao lop con
        code.....

        --> dung tool (generate)
     vd2:
        super.info(....) chi goi den lop cha
     */

}
