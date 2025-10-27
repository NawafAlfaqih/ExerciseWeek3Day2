package org.example;

public class Square extends Rectangle {

    public Square() {
        setLength(0);
    }

    public Square(int side) {
        super(side,0);
    }

    public Square(int side, String color, boolean filled) {
        super(side, 0, color, filled);
    }

    public double getSide() {
        return getWidth();
    }

    public void setSide(double side){
        setWidth(side);
    }

    public double getArea() {
        return getWidth() * getWidth();
    }

    public double getPerimeter() {
        return getWidth() * 4;
    }

    public String toString() {
        return "A Square with a side = "+ getSide() +" which is a subclass of " + super.toString();
    }
}
