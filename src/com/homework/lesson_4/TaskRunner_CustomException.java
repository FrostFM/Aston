package com.homework.lesson_4;

public class TaskRunner_CustomException {
    public static void main(String[] args) {
        String[][] stringArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };
        String[][] stringInValidArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "g", "12"},
                {"13", "14", "15", "16"}
        };
        String[][] stringArrayInValidSize = {
                {"1", "2", "3"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };
        int result = sumArrayElements(stringArray);
        System.out.println(result);
    }

    public static int sumArrayElements(String[][] array) {
        validateArray(array);
        int sum = 0;
        for (int i = 0; i <array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                try {
                    sum = sum + Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e){
                    throw new MyArrayDataException(String.format("Неверный формат числа в [%d][%d]: `%s`", i, j, array[i][j]));
                }
            }
        }
        return sum;
    }

    public static void validateArray(String[][] array) {
        if (array == null) {
            throw new MyArraySizeException("Массив не должен быть пустым");
        }
        if (array.length != 4) {
            throw new MyArraySizeException("Неверный размер массива, ожидается размер 4x4, текущий размер строк: " + array.length);
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] == null) {
                throw new MyArrayDataException(String.format("Строка %d не может быть Null, " + i));
            }
            if (array[i].length != 4) {
                throw new MyArraySizeException(String.format("Должен быть 4 столбца в строке %d, содержится %d ", i, array[i].length));
            }
        }
    }

}

