package com.homework.lesson_3.task_2;

public class Rectangle extends Figure {
    private double width;
    private double height;
    private String name;

    public Rectangle(String name, double width, double height, String fillColor, String borderColor) {
        super(fillColor, borderColor);
        this.width = width;
        this.height = height;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public double getArea() {
        return width * height;
    }
}
