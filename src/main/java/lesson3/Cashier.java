package lesson3;

public class Cashier {

    private String name;
    private String phone;
    private String ipn;
    private String status;
    private int salesCount;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Invalid name");
            return;
        }

        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone != null && phone.startsWith("+380") && phone.length() == 13) {
            this.phone = phone;
        } else {
            System.out.println("Некоректний номер телефону");
        }
    }

    public String getIpn() {
        return ipn;
    }

    public void setIpn(String ipn) {
        this.ipn = ipn;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getSalesCount() {
        return salesCount;
    }

    public void setSalesCount(int salesCount) {
        this.salesCount = salesCount;
    }
}
