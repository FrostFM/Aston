package com.homework.lesson_3.task_2;

public class Circle extends Figure {
    private double radius;
    private String name;

    public Circle(String name, double radius, String fillColor, String borderColor) {
        super(fillColor, borderColor);
        this.radius = radius;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}