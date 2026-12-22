import java.util.Scanner;

// Parent class
class Product {

    String productName;
    int price;

    Product(String productName, int price) {
        this.productName = productName;
        this.price = price;
    }

    int calculatePrice() {
        return price;
    }

    void display() {
        System.out.println(productName + " - Rs." + price);
    }
}


class PremiumProduct extends Product {

    int discount;

    PremiumProduct(String productName, int price, int discount) {
        super(productName, price);
        this.discount = discount;
    }

    @Override
    int calculatePrice() {

        int offer = price * discount / 100;

        return price - offer;
    }

    void showOffer() {
        System.out.println("Premium offer: " + discount + "% OFF");
    }
}

public class Ecommerce {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product[] products = {
            new Product("Mouse", 500),
            new PremiumProduct("Keyboard", 2000, 10),
            new Product("USB Cable", 300),
            new PremiumProduct("Headphones", 3000, 20)
        };

        System.out.println("---- PRODUCT LIST ----");

        for (int i = 0; i < products.length; i++) {
            System.out.print((i + 1) + ". ");
            products[i].display();
        }

        System.out.print("\nChoose product: ");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= products.length) {

            Product selected = products[choice - 1];

            System.out.println("\n---- BILL DETAILS ----");
            System.out.println("Product: " + selected.productName);
            System.out.println("Original Price: Rs." + selected.price);

            if (selected instanceof PremiumProduct) {

                PremiumProduct premium = (PremiumProduct) selected;

                premium.showOffer();

                System.out.println(
                    "Final Price: Rs." + premium.calculatePrice()
                );

            } else {

                System.out.println("No offer available");

                System.out.println(
                    "Final Price: Rs." + selected.calculatePrice()
                );
            }

        } else {
            System.out.println("Invalid product selection!");
        }

        sc.close();
    }
}