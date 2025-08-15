package com.homework.lesson_3.task_2;

public abstract class Figure implements GeometricFigures {
    protected String fillColor;
    protected String borderColor;

    public Figure(String fillColor, String borderColor) {
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public String fillColor() {
        return fillColor;
    }

    @Override
    public String borderColor() {
        return borderColor;
    }
}