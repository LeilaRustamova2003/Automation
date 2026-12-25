package sinifler.tapsiriq1;
//Tapşırıq 1: Rectangle — width, height (private), constructor, getArea(),
//getPerimeter(), isSquare(), printInfo(). Ölçü mənfi və ya sıfır olarsa, 1 qəbul edilsin.
public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.width = width > 0 ? width : 1;
        this.height = height > 0 ? height : 1;
    }

    public double getArea() {
        return width * height;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    public boolean isSquare() {
        return width == height;
    }


    public void printInfo() {
        System.out.println("En: " + width);
        System.out.println("Uzun: " + height);
        System.out.println("Sahe: " + getArea());
        System.out.println("Peremetr: " + getPerimeter());
        System.out.println("Kvadratdir? " + isSquare());
    }
}
