package com.comarch.szkolenia.enumy;

public class App {
    public static void main(String[] args) {
        Order order = new Order(1, "Jan Kowalski", Order.Status.NEW);
        Order order2 = new Order(1, "Jan Kowalski", Order.Status.CANCELLED);
        Order order3 = new Order(1, "Jan Kowalski", Order.Status.PAID);

        Console console = Console.NINTENDO_SWITCH;
        System.out.println(console.getBrand());
        console.setReleaseYear(123);

        Console console2 = Console.NINTENDO_SWITCH;
        System.out.println(console2.getReleaseYear());
    }
}
