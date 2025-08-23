package com.homework.lesson_1;

public class Task9 {
    public static boolean isLeapYear(int year) {
        if (year < 0) {
            return false;
        } else if (year % 400 == 0 || year % 4 == 0 && year % 100 != 0) {
            return true;
        } else {
            return false;
        }
    }
}
