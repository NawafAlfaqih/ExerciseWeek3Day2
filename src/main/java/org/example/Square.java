package org.example;

public class Square extends Rectangle {

    public Square() {}

    public Square(int side) {
        super(side,side);
    }

    public Square(int side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    public double getSide() {
        return getWidth();
    }

    public void setSide(double side){
        setWidth(side);
        setLength(side); //for only data to be correct when calling Rectangle's toString() method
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
