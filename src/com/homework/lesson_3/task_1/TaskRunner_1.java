package com.homework.lesson_3.task_1;

public class TaskRunner_1 {
    private static int foodInBowl = 50;

    public static void main(String[] args) {
        Cat[] cats = {
                new Cat("Мурзик", 15),
                new Cat("Барсик", 20),
                new Cat("Рыжик", 25),
                new Cat("Васька", 10)
        };

        System.out.println("Начальное количество еды " + foodInBowl);

        for (Cat cat : cats) {
            foodInBowl = cat.eatFromBowl(foodInBowl);
        }

        System.out.println("Остаток еды: " + foodInBowl);
        foodInBowl = addFood(foodInBowl, 30);
        System.out.println("После добавления: " + foodInBowl);

        Animal cat = new Cat("Вася", 3);
        cat.run(150);
        cat.swim(5);

        Animal dog = new Dog("Пират");
        dog.run(1000);
        dog.swim(2);

        int result = Animal.getTotalCount();
        System.out.println("Всего животных " + result);

        int resultDogs = Dog.getDogCount();
        System.out.println("Всего собак " + resultDogs);

        int resultCats = Cat.getCatCount();
        System.out.println("Всего котов " + resultCats);
    }

    public static int addFood(int currentFood, int amount) {
        if (amount > 0) {
            return currentFood + amount;
        }
        System.out.println("Нельзя добавить отрицательное количество еды");
        return currentFood;
    }
}
