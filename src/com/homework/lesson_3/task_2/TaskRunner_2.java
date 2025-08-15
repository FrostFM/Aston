package com.homework.lesson_3.task_2;

public class TaskRunner_2 {

    public static void main(String[] args) {
        Circle circle = new Circle("Круг", 5.0, "Red", "Black");
        Rectangle rectangle = new Rectangle("Прямоугольник", 4.0, 6.0, "Blue", "Green");
        Triangle triangle = new Triangle("Треугольник", 3.0, 4.0, 5.0, "Yellow", "Brown");

        System.out.println("Фигура " + circle.getName());
        try {
            System.out.println("Периметр " + circle.getPerimeter());
        } catch (UnsupportedOperationException e) {
            System.out.println("Периметр недоступен для этой фигуры");
        }
        System.out.println("Площадь " + circle.getArea());
        System.out.println("Цвет заливки " + circle.fillColor());
        System.out.println("Цвет границы " + circle.borderColor());

        System.out.println("Фигура " + rectangle.getName());
        try {
            System.out.println("Периметр " + rectangle.getPerimeter());
        } catch (UnsupportedOperationException e) {
            System.out.println("Периметр недоступен для этой фигуры");
        }
        System.out.println("Площадь " + rectangle.getArea());
        System.out.println("Цвет заливки " + rectangle.fillColor());
        System.out.println("Цвет границы " + rectangle.borderColor());

        System.out.println("Фигура " + triangle.getName());
        try {
            System.out.println("Периметр " + triangle.getPerimeter());
        } catch (UnsupportedOperationException e) {
            System.out.println("Периметр недоступен для этой фигуры");
        }
        System.out.println("Площадь " + triangle.getArea());
        System.out.println("Цвет заливки " + triangle.fillColor());
        System.out.println("Цвет границы " + triangle.borderColor());
    }
}
