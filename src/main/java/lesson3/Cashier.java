package lesson3;

public class Cashier {

    String name;
    String phone;
    String ipn;
    String status;
    int salesCount;

    public Cashier(String name, String phone, String ipn, String status, int salesCount) {
        this.name = name;
        this.phone = phone;
        this.ipn = ipn;
        this.status = status;
        this.salesCount = salesCount;
    }

    public void block() {
        status = "BLOCKED";
    }

    public void activate() {
        status = "ACTIVE";
    }

    public void makeSale() {
        salesCount++;
    }
}
