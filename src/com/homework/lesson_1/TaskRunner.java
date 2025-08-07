package com.homework.lesson_1;

public class TaskRunner {
    public static void main(String[] args) {
        Task1.printThreeWords();
        System.out.println();

        Task2.checkSumSign();
        System.out.println();

        Task3.printColor();
        System.out.println();

        Task4.compareNumbers();
        System.out.println();

        boolean result = Task5.checkSumTwoVariables(10, 10);
        System.out.println(result);
        System.out.println();

        Task6.checkPositiveNegativeNumber(-654);
        System.out.println();

        boolean resultValue = Task7.checkPositiveNegativeNumberTrueFalse(-65);
        System.out.println(resultValue);
        System.out.println();

        Task8.repeatLine("Text",2000);
        System.out.println();

        boolean resultYear = Task9.isLeapYear(400);
        System.out.println(resultYear);
        System.out.println();

        Task10.replacingArrayElements();
        System.out.println();

        Task11.fillingArray();
        System.out.println();

        Task12.multiplyingArrayElements();
        System.out.println();

        Task13.twoDimensionalArray();
        System.out.println();

        int[] resultMassive = Task14.fillingArray(5,10);
        for (int line : resultMassive) {
            System.out.println(line);
        }
    }
}
