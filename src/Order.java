public class Order {
    private String customerName;
    private String category;
    private int price;
    private int quantity;

    public Order(String customerName, String category, int price, int quantity) {
        this.customerName = customerName;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCategory() {
        return category;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}