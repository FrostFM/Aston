package com.homework.lesson_2;

import java.time.LocalDate;

public class Product {
    private String title;
    private LocalDate productionDate;
    private String manufacturer;
    private String country;
    private double price;
    private boolean isBooked;

    public Product(String title, String manufacturer, String country, double price, boolean isBooked) {
        this.title = title;
        this.productionDate = LocalDate.now();
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.isBooked = isBooked;
    }
    public void productInfo() {
        System.out.println("Информация о товаре");
        System.out.println("Наименование: " + title);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + country);
        System.out.println("Цена: " + price);
        System.out.println("Состояние бронирования покупателем: " + isBooked);
    }
}
