package com.generalassembly.oop;

public class Rectangle extends Shape{
private double width;
private double height;

public Rectangle(double w , double h){
    this.width = w;
    this.height = h;
}

@Override
public double getCircumference() {
    return 2 * (width + height);
}

    @Override
    public double getArea() {
        return  width * height;
    }
}

