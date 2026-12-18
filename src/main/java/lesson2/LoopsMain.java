package lesson2;

public class LoopsMain {

    public static void main(String[] args) {

//        for (int i = 0; i < 50; i++) {
//            createTransaction();
//        }
//
//        for (int i = 0; i <= 50; i++) {
//            createTransaction();
//        }
//
//        for (int i = 5; i > 0; i--) {
//            System.out.println(i);
//        }

        String[] statuses = {
                "SUCCESS",
                "FAIL",
                "SUCCESS",
                "SUCCESS"
        };

//        for (int i = 0; i < statuses.length; i++) {
//            System.out.println(statuses[i]);
//        }

        for (String status : statuses) {
            if (status.equals("SUCCESS")) {
                System.out.println(status);
            }
        }

//        int count = 0;
//        while (count < 5) {
//            System.out.println(count);
//        }

//        int page = 1;
//        boolean hasNextPage;
//        do {
//            hasNextPage = getProducts().hasNextPage;
//            page++;
//        } while (hasNextPage);
    }

    public static void createTransaction() {
        System.out.println("Створення транзакції");
    }
}
