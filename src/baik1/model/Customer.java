package baik1.model;

public class Customer {
    private String customerId;
    private String email;
    private String address;

    public Customer(String customerId, String email, String address) {
        this.customerId = customerId;
        this.email = email;
        this.address = address;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }
}
