package com.homework.lesson_1;

public class Task8 {
    public static void repeatLine(String line, int repeat) {
        if (repeat <= 0) {
            return;
        }
        for (int i = 0; i < repeat; i++) {
            System.out.println(line);
        }
    }
}
