package com.homework.lesson_3.task_1;

public class Dog extends Animal {
    private static int dogCount = 0;
    private final static int maxDistanceRun = 500;
    private final static int maxDistanceSwim = 10;

    public Dog(String name) {
        super(name);
        dogCount++;
    }

    @Override
    public void run(int distance) {
        if (distance <= maxDistanceRun) {
            System.out.println("Cобака " + getName() + " пробежала " + distance + "м");
        } else {
            System.out.println("Собака " + getName() + " не смогла пробежать " + distance + "м");
        }
    }

    @Override
    public void swim(int distance) {
        if (distance <= maxDistanceSwim) {
            System.out.println("Собака " + getName() + " проплыла " + distance + "м");
        } else {
            System.out.println("Собака " + getName() + " не смогла проплыть " + distance + "м и утонула");
        }
    }

    public static int getDogCount() {
        return dogCount;
    }
}
