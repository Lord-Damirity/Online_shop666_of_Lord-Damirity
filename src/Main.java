
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Product p1 = new Product();
        Product p2 = new Product("iPhone 15 Plus", 553990, 2312, true);

        System.out.println("Products");
        System.out.println(p2.getInfo());

        System.out.println("Old price: " + p2.getPrice());
        p2.setPrice(540000);
        System.out.println("New price: " + p2.getPrice());

        p2.sell(1);
        System.out.println(p2.getInfo());

        // Customer
        System.out.println("\nCustomer");

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter age: ");
        int age = input.nextInt();

        Customer c2 = new Customer(name, age, 50000);

        System.out.println(c2.getInfo());

        System.out.println("Old balance: " + c2.getBalance());
        c2.addMoney(20000);
        System.out.println("New balance: " + c2.getBalance());

        // Order
        Order o1 = new Order();
        Order o2 = new Order(1, "Apple Vision Pro", 1189000, false);

        System.out.println("\nOrder");
        System.out.println(o2.getInfo());

        o2.pay();
        System.out.println(o2.getInfo());

        // Apple Store
        System.out.println("\nApple Store");

        Product[] products = {
                new Product("Apple Vision Pro", 1189000, 3211, true),
                new Product("iPhone 15 Plus", 553990, 4443, true),
                new Product("Apple Watch Series 10", 179990, 1211, true)
        };

        for (Product p : products) {
            System.out.println(p.getInfo());
        }

        System.out.println("\nTotal customers: " + Customer.getCount());

        input.close();
    }
}
