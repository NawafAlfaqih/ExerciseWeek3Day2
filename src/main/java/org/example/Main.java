package org.example;

public class Main {
    public static void main(String[] args) {

        Shape s1 = new Shape("Yellow", false);
        Shape s2 = new Shape();
        System.out.println(s1);
        System.out.println(s2);

        System.out.println();

        Circle c1 = new Circle("White", true, 10);
        Circle c2 = new Circle(12);
        Circle c3 = new Circle();
        c2.setColor("Purple");
        c2.setFilled(false);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println("The area of c1 = "+c1.getArea());
        System.out.println("The perimeter of c1 = "+c1.getPerimeter());

        System.out.println();

        Rectangle r1 = new Rectangle(10, 5, "Blue", true);
        Rectangle r2 = new Rectangle(5, 6);
        Rectangle r3 = new Rectangle();
        r2.setLength(7);
        r2.setWidth(3.5);
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
        System.out.println("The area r1 = "+r1.getArea());
        System.out.println("The perimeter r1 = "+r1.getPerimeter());

        System.out.println();

        Square sq1 = new Square(10, "Red", false);
        Square sq2 = new Square(100);
        Square sq3 = new Square();
        sq2.setSide(2);
        System.out.println(sq1);
        System.out.println(sq2);
        System.out.println(sq3);
        System.out.println("The area of sq1 = "+sq1.getArea());
        System.out.println("The perimeter of sq1 = "+sq1.getPerimeter());
    }
}