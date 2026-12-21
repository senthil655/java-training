
import java.util.Scanner;

class Customer {

    private String customerName;
    private int ratePerUnit;
    private int previousUnit;
    private int currentUnit;

    // Constructor
    public Customer(String customerName, int ratePerUnit,
                    int previousUnit, int currentUnit) {

        this.customerName = customerName;
        this.ratePerUnit = ratePerUnit;
        this.previousUnit = previousUnit;
        this.currentUnit = currentUnit;
    }

    // Calculate consumed units
    public int calculateUnits() {
        return currentUnit - previousUnit;
    }

    // Calculate electricity bill
    public int calculateBill() {
        return calculateUnits() * ratePerUnit;
    }

    // Get customer name
    public String getCustomerName() {
        return customerName;
    }

    // Display customer details
    public void displayDetails() {

        System.out.println(customerName + "\t\t"
                + previousUnit + "\t\t"
                + currentUnit + "\t\t"
                + calculateUnits() + "\t\t"
                + calculateBill());
    }
}

public class ElectricityBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customers: ");
        int n = sc.nextInt();

        Customer[] customers = new Customer[n];

        // Get customer details
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Customer " + (i + 1) + " Details");

            sc.nextLine(); // Clear input buffer

            System.out.print("Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Rate Per Unit: ");
            int rate = sc.nextInt();

            System.out.print("Previous Reading: ");
            int previous = sc.nextInt();

            System.out.print("Current Reading: ");
            int current = sc.nextInt();

            if (current < previous || rate < 0) {
                System.out.println("Invalid reading or rate. Try again.");
                i--;
                continue;
            }

            customers[i] = new Customer(name, rate, previous, current);
        }

        // Display all customer details
        System.out.println("\n========== CUSTOMER ELECTRICITY REPORT ==========");

        System.out.println("Name\t\tPrevious\tCurrent\t\tUnits\t\tBill");

        for (int i = 0; i < n; i++) {
            customers[i].displayDetails();
        }

        // Find highest and lowest consumption
        int highest = 0;
        int lowest = 0;

        for (int i = 1; i < n; i++) {

            if (customers[i].calculateUnits() >
                    customers[highest].calculateUnits()) {

                highest = i;
            }

            if (customers[i].calculateUnits() <
                    customers[lowest].calculateUnits()) {

                lowest = i;
            }
        }

        // Display highest consumption
        System.out.println("\n========== HIGHEST CONSUMPTION ==========");

        int maxUnits = customers[highest].calculateUnits();

        for (int i = 0; i < n; i++) {

            if (customers[i].calculateUnits() == maxUnits) {
                System.out.println("Customer: " + customers[i].getCustomerName());
                System.out.println("Units Consumed: " + maxUnits);
                System.out.println("Bill: " + customers[i].calculateBill());
            }
        }

        // Display lowest consumption
        System.out.println("\n========== LOWEST CONSUMPTION ==========");

        int minUnits = customers[lowest].calculateUnits();

        for (int i = 0; i < n; i++) {

            if (customers[i].calculateUnits() == minUnits) {
                System.out.println("Customer: " + customers[i].getCustomerName());
                System.out.println("Units Consumed: " + minUnits);
                System.out.println("Bill: " + customers[i].calculateBill());
            }
        }

        sc.close();
    }
}
