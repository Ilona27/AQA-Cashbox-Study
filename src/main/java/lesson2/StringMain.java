package lesson2;

public class StringMain {

    public static void main(String[] args) {
        String cashierName = "Олександр";

//        String status = "ACTIVE";
//        String status1 = new String("ACTIVE");

//        String role1 = "CASHIER";
//        String role2 = "CASHIER";
//        System.out.println(role2 == role1);
//        System.out.println(role2.equals(role1));

//        String status = "ACTIVE TEST";
//        status = status.replace("TEST", "PROD");
//        System.out.println(status);

        String pin = "000000";
        System.out.println(pin.length());

        String errorMessage = "помилка: некоректний ПІН у касира";
        boolean isContains = errorMessage.contains("123231");
        System.out.println(isContains);

        String shopName = " МАГАЗИН 1 ";
        String cleaned = shopName.trim();
        System.out.println(cleaned);

        String receiptId = "CHECK-2026-12345";
        String number = receiptId.substring(3);
        String number2 = receiptId.substring(3, 7);
        System.out.println(number2);

        String receiptId2 = "CHECK;2026;12345";
        String[] parts = receiptId2.split(";");
        String firstPart = parts[0];
        System.out.println(firstPart);

        String name1 = "";
        String name2 = " ";
        System.out.println(name1.isEmpty());
        System.out.println(name2.isEmpty());
        System.out.println(name1.isBlank());
    }
}
