package com.generalassembly.oop;

public class Main {

    public static void main(String[] args) {

        Triangle t = new Triangle(3,4,5);
        Rectangle r = new Rectangle(4,5);
        Circle c = new Circle(4);
        Sqaure s = new Sqaure(4);

        System.out.println(getCircumferenceAndArea(t));
        System.out.println(getCircumferenceAndArea(r));
        System.out.println(getCircumferenceAndArea(c));
        System.out.println(getCircumferenceAndArea(s));

    }




    private static String getCircumferenceAndArea(Shape shape){
        return shape.getClass().getSimpleName() + "Circumference,Area" + shape.getCircumference() + "," + shape.getArea();
    }

}

