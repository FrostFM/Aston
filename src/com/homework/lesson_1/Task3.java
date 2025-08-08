package com.homework.lesson_1;

public class Task3 {
    public static void printColor() {
        int value = 616;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Жёлтый");
        } else {
            System.out.println("Зелёный");
        }
    }
}