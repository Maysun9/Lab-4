package org.example;

public class Main {
    static void main() {
        System.out.println("********************* Circle **********************");
        Circle c1 = new Circle();
        c1.setRadius(5.2);
        System.out.println("The circle with radius: " +c1.getRadius());
        System.out.println("area is " + c1.calculateArea());
        System.out.println("circumference is " + c1.calculateCircumference());

        System.out.println("\n");

        System.out.println("********************* Rectangle **********************");
        Rectangle r1 = new Rectangle();
        r1.setWidth(8.0);
        r1.setHeight(9.0);
        System.out.println("The rectangle with width: " +r1.getWidth());
        System.out.println("height is " + r1.getHeight());
        System.out.println("area is " + r1.calculateArea());
        System.out.println("perimeter is " + r1.getHeight());


        System.out.println("********************* Triangle **********************");
        Triangle t1 = new Triangle();
        t1.setHeight(6.0);
        t1.setBase(8.0);
        System.out.println("The triangle with height: " +t1.getHeight());
        System.out.println("base is " + t1.getBase());
        System.out.println("area is "+ t1.calculateArea());
        System.out.println("perimeter is "+ t1.calculateCircumference());

    }
}
