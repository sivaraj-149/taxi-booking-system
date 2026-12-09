import service.TaxiService;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaxiService taxiService = new TaxiService();
        while (true) {
            System.out.println("========Taxi Booking System==========");
            System.out.println("1. Book Taxi");
            System.out.println("2. Display Taxi Details");
            System.out.println("3. Display Taxi Booking De1tails");
            System.out.println("4. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Enter Customer ID :");
                    int customerId = sc.nextInt();
                    System.out.println("Enter Pickup Point (A-F) :");
                    char pickup = Character.toUpperCase(sc.next().charAt(0));
                    System.out.println("Enter Destination Point (A-F) :");
                    char drop = Character.toUpperCase(sc.next().charAt(0));
                    System.out.println("Enter Pickup Time :");
                    int pickupTime = sc.nextInt();
                    taxiService.bookTaxi(customerId,pickup,drop,pickupTime);
                    break;

                    case 2:
                        taxiService.displayTaxiDetails();
                        break;

                    case 3:
                        taxiService.displayBookingDetails();
                        break;

                    case 4:
                        System.out.println("Thank you");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice");
            }
        }
    }
}