
class Customer {

    String customerName;
    int previousUnit;
    int currentUnit;

    static int rate = 5;

   
    Customer(String customerName, int previousUnit, int currentUnit) {
        this.customerName = customerName;
        this.previousUnit = previousUnit;
        this.currentUnit = currentUnit;
    }

    int calculateUnits() 
    
    {
        return currentUnit - previousUnit;
    }

    int calculateBill() {
        return calculateUnits() * rate;
    }

    void displayDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Previous Reading: " + previousUnit);
        System.out.println("Current Reading: " + currentUnit);
        System.out.println("Units Consumed: " + calculateUnits());
        System.out.println("Bill Amount: Rs." + calculateBill());
        System.out.println();
    }
}

public class CurrentBill {

    public static void main(String[] args) {

    
        Customer customer1 = new Customer("Senthil", 100, 250);
        Customer customer2 = new Customer("Kumar", 200, 450);
        Customer customer3 = new Customer("Arun", 150, 300);
        Customer customer4 = new Customer("Ajith", 300, 700);

    
        Customer[] customers = {
            customer1, customer2, customer3, customer4
        };

        System.out.println("--- Electricity Bill Report ---");

        for (int i = 0; i < customers.length; i++) {
            customers[i].displayDetails();
        }

        
        int high = 0;
        int low = 0;

        for (int i = 1; i < customers.length; i++) {

            if (customers[i].calculateUnits() >
                customers[high].calculateUnits()) {
                high = i;
            }

            if (customers[i].calculateUnits() <
                customers[low].calculateUnits()) {
                low = i;
            }
        }

        System.out.println("--- Highest Consumption Customer ---");
        customers[high].displayDetails();

        System.out.println("--- Lowest Consumption Customer ---");
        customers[low].displayDetails();
    }
}
