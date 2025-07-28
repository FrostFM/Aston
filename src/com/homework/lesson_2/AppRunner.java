package com.homework.lesson_2;

public class AppRunner {
    public static void main(String[] args) {
        Product mobilePhone = new Product("Samsung A50", "Samsung", "South Korea", 1000.20, true);
        mobilePhone.productInfo();

        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "Samsung Corp.","South Korea", 1000.20, true);
        productsArray[1] = new Product("iPhone 14", "Apple Corp.","USA", 2000.20, true);
        productsArray[2] = new Product("Nokia 3310", "Russia Corp.","Russia", 1500.22, false);
        productsArray[3] = new Product("Xiaomi 4410", "Xiaomi Corp.","Chine", 900.30, true);
        productsArray[4] = new Product("Lenovo", "Lenovo Group Limited","Chine", 1200.15, false);
    }
}
