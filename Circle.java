package org.example;

public  class Circle extends Shape{
    public double radius;
    public Circle(){}
    public Circle(double radius){
        this.radius=radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
    @Override
    public double calculateArea() {
        return 3.14*radius*radius;
    }

    @Override
    public double calculateCircumference() {
        return 3.14 *2*radius;
    }
}
