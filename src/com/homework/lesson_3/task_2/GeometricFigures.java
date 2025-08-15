package com.homework.lesson_3.task_2;

public interface GeometricFigures {
    String fillColor();

    String borderColor();

    default double getPerimeter() {
        throw new UnsupportedOperationException();
    }

    default double getArea() {
        throw new UnsupportedOperationException();
    }
}
