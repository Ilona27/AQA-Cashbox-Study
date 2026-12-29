package lesson3;

public class Main {

    public static void main(String[] args) {
        Cashier cashier = new Cashier("Олександр", "+38888123456", "11111", "ACTIVE", 0);

//        System.out.println(cashier.status);
//        cashier.block();
//        System.out.println(cashier.status);
//        cashier.activate();
//        System.out.println(cashier.status);

        Cashier cashier2 = new Cashier("Sasha");
        cashier2.activate();

        boolean isCashierActive = cashier2.isActive();
        System.out.println(isCashierActive);

        cashier2.makeSale(100);
//        System.out.println(cashier2.salesCount);
//        cashier2.name = "Олег";
//        cashier2.phone = "+38888123456";
//        cashier2.ipn = "11111";
//        cashier2.status = "BLOCKED";
//
//        Cashier cashier4 = new Cashier();
//        Cashier cashier5 = new Cashier();
//        cashier4.activate();
//        cashier5.activate();
//
//        cashier5.block();
//
//        cashier4.makeSale();
//        cashier4.makeSale();
//        cashier4.makeSale();
//        System.out.println(cashier4.salesCount);

//        System.out.println(cashier4.status);
//        System.out.println(cashier5.status);

        Cashier cashier1 = new Cashier("sasha", "123", "7875495");
    }
}
