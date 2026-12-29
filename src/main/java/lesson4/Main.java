package lesson4;

import lesson3.Cashier;

public class Main {

    public static void main(String[] args) {
        Cashier cashier = new Cashier("Олександр");
        cashier.setPhone("123");
        System.out.println(cashier.getPhone());
    }
}
