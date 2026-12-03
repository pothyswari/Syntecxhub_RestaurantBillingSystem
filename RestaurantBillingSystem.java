package RestaurantBillingSystem;
 import java.util.ArrayList;
import java.util.Scanner;

class MenuItem {
    String name;
    double price;

    MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class RestaurantBillingSystem {

    static ArrayList<MenuItem> menu = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        menu.add(new MenuItem("Pizza", 150));
        menu.add(new MenuItem("Burger", 100));
        menu.add(new MenuItem("Sandwich", 80));
        menu.add(new MenuItem("Juice", 50));
        menu.add(new MenuItem("Coffee", 40));

        int choice;

        do {
            System.out.println("\n===== RESTAURANT BILLING SYSTEM =====");
            System.out.println("1. Display Menu");
            System.out.println("2. Add Menu Item");
            System.out.println("3. Remove Menu Item");
            System.out.println("4. Place Order");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayMenu();
                    break;
                case 2:
                    addItem();
                    break;
                case 3:
                    removeItem();
                    break;
                case 4:
                    placeOrder();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    static void displayMenu() {
        System.out.println("\n----- FOOD MENU -----");

        for (int i = 0; i < menu.size(); i++) {
            System.out.println((i + 1) + ". "
                    + menu.get(i).name + " - Rs."
                    + menu.get(i).price);
        }
    }

    static void addItem() {
        sc.nextLine();

        System.out.print("Enter food name: ");
        String name = sc.nextLine();

        System.out.print("Enter food price: ");
        double price = sc.nextDouble();

        if (price <= 0) {
            System.out.println("Price must be greater than zero!");
            return;
        }

        menu.add(new MenuItem(name, price));
        System.out.println("Food item added successfully!");
    }

    static void removeItem() {
        displayMenu();

        if (menu.isEmpty()) {
            System.out.println("Menu is empty!");
            return;
        }

        System.out.print("Enter item number to remove: ");
        int number = sc.nextInt();

        if (number >= 1 && number <= menu.size()) {
            MenuItem removed = menu.remove(number - 1);
            System.out.println(removed.name + " removed successfully!");
        } else {
            System.out.println("Invalid item number!");
        }
    }

    static void placeOrder() {

        displayMenu();

        double total = 0;
        String receipt = "";
        String more = "yes";

        while (more.equalsIgnoreCase("yes")) {

            if (menu.isEmpty()) {
                System.out.println("No food items available!");
                return;
            }

            System.out.print("Enter item number: ");
            int number = sc.nextInt();

            if (number < 1 || number > menu.size()) {
                System.out.println("Invalid item number!");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity = sc.nextInt();

            if (quantity <= 0) {
                System.out.println("Quantity must be positive!");
                continue;
            }

            MenuItem item = menu.get(number - 1);
            double amount = item.price * quantity;

            total += amount;

            receipt += item.name + " x " + quantity
                    + " = Rs." + amount + "\n";

            System.out.print("Order more? (yes/no): ");
            more = sc.next();
        }

        double gst = total * 0.05;
        double grandTotal = total + gst;

        System.out.println("\n========== CUSTOMER RECEIPT ==========");
        System.out.println(receipt);
        System.out.printf("Subtotal: Rs.%.2f%n", total);
        System.out.printf("GST (5%%): Rs.%.2f%n", gst);
        System.out.printf("Grand Total: Rs.%.2f%n", grandTotal);
        System.out.println("======================================");
        System.out.println("          THANK YOU!");
    }
}