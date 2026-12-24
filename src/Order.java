
public class Order {
    private int id;
    private String product;
    private double total;
    private boolean paid;

    public Order() {
        this(0, "Unknown", 0, false);
    }

    public Order(int id, String product, double total, boolean paid) {
        this.id = id;
        this.product = product;
        this.total = total;
        this.paid = paid;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        if (total >= 0) {
            this.total = total;
        }
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }

    public String getInfo() {
        return "Order: " + id + ", Product: " + product
                + ", Total: " + total + ", Paid: " + paid;
    }

    public void pay() {
        if (!paid && total > 0) {
            paid = true;
        }
    }
}
