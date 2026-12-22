
import java.util.Scanner;

class HotelRoom {

    private int roomNumber;
    private String roomType;
    private int price;
    private boolean booked;

    HotelRoom(int roomNumber, String roomType, int price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.booked = false;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return !booked;
    }

    public void bookRoom() {
        booked = true;
    }
}

public class  HotelBooking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HotelRoom[] rooms = {

            new HotelRoom(101, "Single", 1000),
            new HotelRoom(102, "Single", 1000),
            new HotelRoom(103, "Single", 1000),

            new HotelRoom(201, "Double", 2000),
            new HotelRoom(202, "Double", 2000),
            new HotelRoom(203, "Double", 2000),

            new HotelRoom(301, "Deluxe", 3000),
            new HotelRoom(302, "Deluxe", 3000),
            new HotelRoom(303, "Deluxe", 3000),

            new HotelRoom(401, "Suite", 5000),
            new HotelRoom(402, "Suite", 5000),
            new HotelRoom(403, "Suite", 5000)
        };

        String again;

        do {

            System.out.print("\nEnter customer name: ");
            String name = sc.nextLine();

            System.out.print("Enter mobile number: ");
            String mobile = sc.nextLine();

            System.out.print("Enter age: ");
            int age = sc.nextInt();

      

            System.out.println("\n--- AVAILABLE ROOM TYPES ---");

            String[] types = {
                "Single", "Double", "Deluxe", "Suite"
            };

            int[] prices = {1000, 2000, 3000, 5000};

            for (int i = 0; i < types.length; i++) {

                boolean available = false;

                for (HotelRoom room : rooms) {

                    if (room.getRoomType().equals(types[i])
                            && room.isAvailable()) {
                        available = true;
                        break;
                    }
                }

                if (available) {
                    System.out.println(
                        (i + 1) + ". " + types[i]
                        + " - Rs." + prices[i]
                    );
                }
            }

            System.out.print("\nChoose room type (1-4): ");
            int choice = sc.nextInt();

            if (choice < 1 || choice > 4) {
                System.out.println("Invalid room type!");
            } else {

                String selectedType = types[choice - 1];

                // Display available room numbers

                System.out.println(
                    "\n--- AVAILABLE " +
                    selectedType.toUpperCase() + " ROOMS ---"
                );

                boolean available = false;

                for (HotelRoom room : rooms) {

                    if (room.getRoomType().equals(selectedType)
                            && room.isAvailable()) {

                        System.out.println(room.getRoomNumber());
                        available = true;
                    }
                }

                if (available) {

                    System.out.print("\nChoose room number: ");
                    int roomChoice = sc.nextInt();

                    boolean booked = false;

                    for (HotelRoom room : rooms) {

                        if (room.getRoomNumber() == roomChoice
                                && room.getRoomType().equals(selectedType)
                                && room.isAvailable()) {

                            room.bookRoom();
                            booked = true;

                            System.out.println("\nBooking successful!");

                            System.out.println("\n--- BOOKING DETAILS ---");
                            System.out.println("Customer: " + name);
                            System.out.println("Mobile: " + mobile);
                            System.out.println("Age: " + age);
                            System.out.println("Room Type: " + selectedType);
                            System.out.println("Room Number: " + roomChoice);
                            System.out.println("Price: Rs." + room.getPrice());

                            break;
                        }
                    }

                    if (!booked) {
                        System.out.println(
                            "Invalid or already booked room!"
                        );
                    }

                } else {
                    System.out.println("No rooms available!");
                }
            }

            sc.nextLine();

            System.out.print(
                "\nDo you want another booking? (yes/no): "
            );

            again = sc.nextLine();

        } while (again.equalsIgnoreCase("yes"));

        System.out.println("\nHotel booking closed!");

        sc.close();
    }
}
