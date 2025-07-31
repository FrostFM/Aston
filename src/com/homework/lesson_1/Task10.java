package com.homework.lesson_1;

public class Task10 {
    public static void replacingArrayElements() {
        int[] massive = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < massive.length; i++) {
            if (massive[i] == 0) {
                massive[i] = 1;
            } else if (massive[i] == 1) {
                massive[i] = 0;
            }
        }
        for (int result : massive) {
            System.out.print(result + " ");
        }
    }
}