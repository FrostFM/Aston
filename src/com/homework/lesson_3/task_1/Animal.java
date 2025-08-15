package com.homework.lesson_3.task_1;

public abstract class Animal {
    private final String name;
    private static int totalCount = 0;

    public Animal(String name) {
        this.name = name;
        totalCount++;
    }

    public abstract void run(int distance);
    public abstract void swim(int distance);

    public String getName() {
        return name;
    }
    public static int getTotalCount() {
        return totalCount;
    }
}
