package com.homework.lesson_3.task_1;

public class Cat extends Animal {
    private static int catCount = 0;
    private final static int maxDistanceRun = 200;
    private boolean satiety;
    private int portion;

    public Cat(String name, int portion) {
        super(name);
        catCount++;
        this.satiety = false;
        this.portion = Math.max(portion, 0);
    }

    @Override
    public void run(int distance) {
        if (distance <= maxDistanceRun) {
            System.out.println("Кот " + getName() + " пробежал " + distance + "м");
        } else {
            System.out.println("Кот " + getName() + " не смог пробежать " + distance + "м");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println("Кот " + getName() + " отказывается плыть, потому что не умеет");
    }

    public static int getCatCount() {
        return catCount;
    }

    public boolean isSatiety() {
        return satiety;
    }

    public int eatFromBowl(int foodInBowl) {
        if (satiety) {
            System.out.println("Кот сыт");
            return foodInBowl;
        }
        if (portion <=0) {
            System.out.println("Для кота мало еды");
            return foodInBowl;
        }
        if (foodInBowl >= portion) {
            satiety = true;
            System.out.println(getName() + " покушал " + portion);
            return foodInBowl - portion;
        } else {
            System.out.println(getName() + " не смог поесть, потому что в миске осталось " + foodInBowl + ". Коту требуется " + portion);
            return foodInBowl;

        }
    }
}
