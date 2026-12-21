class Account{
    String customerName;
    int depositAmount;
    double interestRate;

    static int years=5;

    Account(String customerName,int depositAmount,double
         interestRate){
        this.customerName=customerName;
        this.depositAmount=depositAmount;
        this.interestRate=interestRate;

    }
    double calculateInterestAmount(){
        return depositAmount*interestRate*years/100.0;
    }

    void displayDetails(){
        System.out.println("Customer Name: " + customerName);
        System.out.println("Deposit Amount: " + depositAmount);
        System.out.println("interest Rate: " + interestRate);
        System.out.println("interest amount credited: " + calculateInterestAmount());
    }
}
public class Intrest{
    public static void main(String[] args) {
        Account customer1 = new Account("Senthil", 4650, 7.8);
        Account customer2 = new Account("Kumar", 20000, 4);
        Account customer3 = new Account("Arun", 15000, 3);
        Account customer4 = new Account("Ajith", 30000, 7);

                Account[] customers = {
            customer1, customer2, customer3, customer4
        };

        System.out.println("--- Intrest Amount received---");

        for (int i = 0; i < customers.length; i++) {
            customers[i].displayDetails();
        }

        
        int high = 0;
        int low = 0;

        for (int i = 1; i < customers.length; i++) {

            if (customers[i].calculateInterestAmount() >
                customers[high].calculateInterestAmount()) {
                high = i;
            }

            if (customers[i].calculateInterestAmount() <
                customers[low].calculateInterestAmount()) {
                low = i;
            }
        }

        System.out.println("--- Highest Interest amount received  Customer ---");
        customers[high].displayDetails();

        System.out.println("--- Lowest Interest amount received  Customer ---");
        customers[low].displayDetails();
    }
}