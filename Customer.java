public class Customer {
    private int CustomerId;
    private String name;
    private String password;

    public Customer(int customerId, String name, String password) {
        CustomerId = customerId;
        this.name = name;
        this.password = password;
    }

    public int getCustomerId() {
        return CustomerId;
    }

    public void setCustomerId(int customerId) {
        CustomerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "CustomerId=" + CustomerId +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
