package com.homework.lesson_5.Task_2;

public class Task_Runner_2 {
    public static void main(String[] args) {
        Telephone_Directory directory = new Telephone_Directory();

        directory.add("Иванов", "123-45-67");
        directory.add("Петров", "234-56-78");
        directory.add("Иванов", "987-65-43");
        directory.add("Смирнов", "345-67-89");

        System.out.println("Телефоны Иванова: " + directory.get("Иванов"));
        System.out.println("Телефоны Петрова: " + directory.get("Петров"));
        System.out.println("Телефоны Смирнова: " + directory.get("Смирнов"));
        System.out.println("Телефоны Кузнецова: " + directory.get("Кузнецов"));
    }
}
