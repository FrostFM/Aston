package com.homework.lesson_4;

public class TaskRunner_ArrayIndexOutOfBoundsException {
    public static void main(String[] args) {
        String[] stringArray = {"1", "2", "65", "66", "344"};
        try {
            System.out.println(stringArray[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Пойманное исключение");
        }
    }
}
