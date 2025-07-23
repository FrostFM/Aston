package com.homework.lesson_1;

public class Task13 {
    public static void twoDimensionalArray() {
        int[][] massive = new int[6][6];
        for (int i = 0; i < massive.length; i++ ) {
            for (int j = 0; j < massive[i].length; j++) {
                if (i == j || i + j == massive.length - 1) {
                    massive[i][j] = 1;
                }
            }
        }
        for (int[] line : massive) {
            for (int num : line) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
