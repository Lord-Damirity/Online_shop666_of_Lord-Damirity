package PACKAGE_NAME;

public class Product {
    private String name;
    private double price;
    private int quantity;
    private boolean available;

    public Product() {
        this("Unknown", 0, 0, false);
    }

    public Product(String name, double price, int quantity, boolean available) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.available = available;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
            this.available = quantity > 0;
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getInfo() {
        return name + " - " + price + " Tenge, Quantity: " + quantity;
    }

    public void sell(int amount) {
        if (amount > 0 && amount <= quantity) {
            quantity -= amount;
            available = quantity > 0;
        }
    }
}
