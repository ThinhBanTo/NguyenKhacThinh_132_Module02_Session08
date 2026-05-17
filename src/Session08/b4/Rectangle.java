package Session08.b4;

public class Rectangle {
    private double width,height;

    public  Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getArea(){
        return this.width*this.height;
    }
    public double getPerimeter(){
        return 2*(this.width+this.height);
    }

    public double getWidth() {
        return this.width;
    }

    public double getHeight() {
        return this.height;
    }
    public String toString() {
        return "Rectangle (width=" + this.width + ", height=" + this.height + ", area= "+this.getArea()+", perimeter="+this.getPerimeter()+")";
    }
}
