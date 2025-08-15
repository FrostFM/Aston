package com.homework.lesson_2;

import java.time.LocalDate;

public class Park {
    public class Attraction {
        private String nameAttraction;
        private String workingHours;
        private double price;

        public Attraction(String nameAttraction, String workingHours, double price) {
            this.nameAttraction = nameAttraction;
            this.workingHours = workingHours;
            this.price = price;
        }

        public void attractionInfo() {
            System.out.println("Название атракциона " + nameAttraction);
            System.out.println("Часы работы " + workingHours);
            System.out.println("Цена " + price);
        }
    }

    public static void main(String[] args) {
        Park park = new Park();

        Park.Attraction carousel = park.new Attraction("Карусель", "с 10:00 до 22:00", 100);
        Park.Attraction panicRoom = park.new Attraction("Кмоната Страха", "с 10:00 до 22:00", 100);

        carousel.attractionInfo();
        panicRoom.attractionInfo();
    }
}
