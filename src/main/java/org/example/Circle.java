package org.example;

public class Circle extends Shape{

    private double radius;
    public static final double PI = Math.PI;

    public Circle () {
        radius = 1.0;
    }

    public Circle (double radius) {
        this.radius = radius;
    }

    public Circle (String color, boolean filled, double radius) {
        super(color, filled);
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return PI * (radius * radius);
    }

    public double getPerimeter() {
        return 2 * PI * radius;
    }

    public String toString() {
        return "A Circle with a radius = "+ getRadius() +" which is a subclass of " +super.toString();
    }

}
