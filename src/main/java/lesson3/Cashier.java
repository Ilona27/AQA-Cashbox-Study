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

    public Cashier(String name, String phone, String ipn) {
        this.name = name;
        this.phone = phone;
        this.ipn = ipn;
    }

    public Cashier(String name) {
        this.name = name;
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

    public void makeSale(int count) {
        salesCount += count;
    }

    public void updatePhone(String newPhone) {
        phone = newPhone;
    }

    public boolean isActive() {
      return "ACTIVE".equals(status);
    }
}
