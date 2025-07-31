package com.homework.lesson_1;

public class Task14 {
    public static int[] fillingArray(int len, int initialValue) {
        int[] massive = new int[len];
        for (int i = 0; i < massive.length; i++) {
            massive[i] = initialValue;
        }
        return massive;
    }
}
