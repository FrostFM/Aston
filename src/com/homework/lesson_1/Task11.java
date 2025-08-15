package com.homework.lesson_1;

public class Task11 {
    public static void fillingArray() {
        int[] mass = new int[100];
        for (int i = 0; i < mass.length; i++) {
            mass[i] = i + 1;
            System.out.println(mass[i]);
        }
    }
}
