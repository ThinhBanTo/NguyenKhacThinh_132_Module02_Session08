package Session08.b4;

public class Main {
    public static void main(String[] args) {
        double largestArea=0;
        Rectangle r1=new Rectangle(3,4), r2=new Rectangle(5,2), r3=new Rectangle(4.5,3.5);
        System.out.println("Rectangle 1: "+r1.toString());
        System.out.println("Rectangle 2: "+r2.toString());
        System.out.println("Rectangle 3: "+r3.toString());

        if (r1.getArea()>largestArea) {
            largestArea=r1.getArea();
        }
        if (r2.getArea()>largestArea) {
            largestArea=r2.getArea();
        }
        if (r3.getArea()>largestArea) {
            largestArea=r3.getArea();
        }
        System.out.println();
        System.out.println("Largest area = "+largestArea);
    }
}
