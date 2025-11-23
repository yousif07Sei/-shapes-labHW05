package com.generalassembly.oop;

public class Circle extends Shape{
    private  double r;
    public  Circle(double radius){
        this.r = radius;
    }

    @Override
    public double getCircumference(){
        return  2 * Math.PI * r;
    }
    @Override
    public double getArea(){
      return  Math.PI * r * r;
    }

}
