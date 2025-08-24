package com.homework.lesson_1;

public class Task12 {
    public static void multiplyingArrayElements() {
        int[] massive = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < massive.length; i++) {
            if (massive[i] < 6) {
                massive[i] = massive[i] * 2;
            }
            System.out.println(massive[i]);
        }
    }
}
