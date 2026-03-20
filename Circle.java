package ABSTRACT_CLASSES;

interface Shape {
    double calculateArea();
}
class Circle implements Shape {
    double radius;

    Circle(double r) {
        radius = r;
    }
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}
class Rectangle implements Shape {
    double length, width;
    Rectangle(double l, double w) {
        length = l;
        width = w;
    }
    public double calculateArea() {
        return length * width;
    }
}
class Main3 {
    public static void main(String[] args) {
        Shape s1 = new Circle(5);
        Shape s2 = new Rectangle(4, 6);
        System.out.println("Circle Area: " + s1.calculateArea());
        System.out.println("Rectangle Area: " + s2.calculateArea());
    }
}
