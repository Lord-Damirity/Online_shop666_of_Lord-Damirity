package PACKAGE_NAME;

public class Customer {
    private String name;
    private int age;
    private double balance;

    private static int count = 0;

    public Customer() {
        this("Unknown", 0, 0);
    }

    public Customer(String name, int age, double balance) {
        this.name = name;
        this.age = age;
        this.balance = balance;
        count++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public String getInfo() {
        return name + ", Age: " + age + ", Balance: " + balance;
    }

    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public static int getCount() {
        return count;
    }
}
