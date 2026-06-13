import java.util.*;

// Parent Class
class Jewellery {
    protected int id;
    protected String name;
    protected double price;

    Jewellery(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void display() {
        System.out.println(id + " | " + name + " | ₹" + price);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

// Child Classes (Inheritance)

class Gold extends Jewellery {
    Gold(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void display() {
        System.out.print("Gold     : ");
        super.display();
    }
}

class Silver extends Jewellery {
    Silver(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void display() {
        System.out.print("Silver   : ");
        super.display();
    }
}

class Platinum extends Jewellery {
    Platinum(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void display() {
        System.out.print("Platinum : ");
        super.display();
    }
}

class Diamond extends Jewellery {
    Diamond(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void display() {
        System.out.print("Diamond  : ");
        super.display();
    }
}

class Ruby extends Jewellery {
    Ruby(int id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void display() {
        System.out.print("Ruby     : ");
        super.display();
    }
}

// Customer Class
class Customer {
    private String customerName;

    Customer(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerName() {
        return customerName;
    }
}

// Transaction Class
class Transaction {
    private String customerName;
    private String itemName;
    private double amount;

    Transaction(String customerName, String itemName, double amount) {
        this.customerName = customerName;
        this.itemName = itemName;
        this.amount = amount;
    }

    public void display() {
        System.out.println(
                "Customer: " + customerName +
                " | Item: " + itemName +
                " | Amount: ₹" + amount);
    }
}

// Main Class
public class Main {

    static ArrayList<Jewellery> items = new ArrayList<>();
    static ArrayList<Transaction> transactions = new ArrayList<>();

    // Add Jewellery
    public static void addItem(Scanner sc) {

        System.out.println("\nChoose Jewellery Type");
        System.out.println("1. Gold");
        System.out.println("2. Silver");
        System.out.println("3. Platinum");
        System.out.println("4. Diamond");
        System.out.println("5. Ruby");
        System.out.print("Enter Choice: ");

        int type = sc.nextInt();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        switch (type) {
            case 1:
                items.add(new Gold(id, name, price));
                break;

            case 2:
                items.add(new Silver(id, name, price));
                break;

            case 3:
                items.add(new Platinum(id, name, price));
                break;

            case 4:
                items.add(new Diamond(id, name, price));
                break;

            case 5:
                items.add(new Ruby(id, name, price));
                break;

            default:
                System.out.println("Invalid Jewellery Type!");
                return;
        }

        System.out.println("Jewellery Added Successfully!");
    }

    // View Jewellery
    public static void viewItems() {

        if (items.isEmpty()) {
            System.out.println("No Jewellery Available.");
            return;
        }

        System.out.println("\n===== AVAILABLE JEWELLERY =====");

        for (Jewellery j : items) {
            j.display(); // Polymorphism
        }
    }

    // Sell Jewellery
    public static void sellItem(Scanner sc) {

        if (items.isEmpty()) {
            System.out.println("No Jewellery Available.");
            return;
        }

        System.out.print("Enter Item ID to Sell: ");
        int id = sc.nextInt();
        sc.nextLine();

        Jewellery found = null;

        for (Jewellery j : items) {
            if (j.getId() == id) {
                found = j;
                break;
            }
        }

        if (found == null) {
            System.out.println("Item Not Found!");
            return;
        }

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        Customer customer = new Customer(customerName);

        System.out.println("\n========== BILL ==========");
        System.out.println("Customer : " + customer.getCustomerName());
        System.out.println("Item     : " + found.getName());
        System.out.println("Amount   : ₹" + found.getPrice());
        System.out.println("==========================");

        // Save Transaction
        transactions.add(
                new Transaction(
                        customer.getCustomerName(),
                        found.getName(),
                        found.getPrice()));

        // Remove Sold Item
        items.remove(found);

        System.out.println("Jewellery Sold Successfully!");
    }

    // Show Transactions
    public static void showTransactions() {

        if (transactions.isEmpty()) {
            System.out.println("No Transactions Found.");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction t : transactions) {
            t.display();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n================================");
            System.out.println("      JEWELLERY STORE");
            System.out.println("================================");
            System.out.println("1. Add Jewellery");
            System.out.println("2. View Jewellery");
            System.out.println("3. Sell Jewellery");
            System.out.println("4. Show Transactions");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addItem(sc);
                    break;

                case 2:
                    viewItems();
                    break;

                case 3:
                    sellItem(sc);
                    break;

                case 4:
                    showTransactions();
                    break;

                case 5:
                    System.out.println("Thank You for Visiting!");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
