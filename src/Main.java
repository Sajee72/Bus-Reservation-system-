import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login login = new Login();
        Customer customerManager = new Customer();
        Bus busManager = new Bus();

        while (true) {
            System.out.println("Bus Booking System");
            System.out.println("1. Login");
            System.out.println("2. Register Customer");
            System.out.println("3. View All Customers");
            System.out.println("4. Update Customer");
            System.out.println("5. Delete Customer");
            System.out.println("6. Register Bus");
            System.out.println("7. View All Buses");
            System.out.println("8. Update Bus");
            System.out.println("9. Delete Bus");
            System.out.println("10. Book Reservation");
            System.out.println("11. Logout");
            System.out.println("12. Exit");
            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter username: ");
                    String username = scanner.nextLine();
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();
                    login.login(username, password);
                    break;
                case 2:
                    if (login.isAuthenticated()) {
                        customerManager.insertCustomer(scanner);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;
                case 3:
                    if (login.isAuthenticated()) {
                        Customer.viewAllCustomers();
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;
                case 4:
                    if (login.isAuthenticated()) {
                        customerManager.updateCustomer(scanner);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;
                case 5:
                    if (login.isAuthenticated()) {
                        customerManager.deleteCustomer(scanner);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;
                case 6:
                    if (login.isAuthenticated()) {
                        busManager.insertBus(scanner);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;
                case 7:
                    if (login.isAuthenticated()) {
                        Bus.viewAllBuses();
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;
                case 8:
                    if (login.isAuthenticated()) {
                        busManager.updateBus(scanner);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;
                case 9:
                    if (login.isAuthenticated()) {
                        busManager.deleteBus(scanner);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;
                case 10:
                    if (login.isAuthenticated()) {
                        busManager.bookReservation(scanner);
                    } else {
                        System.out.println("Please login first.");
                    }
                    break;
                case 11:
                    login.logout();
                    break;
                case 12:
                    System.out.println("Exiting system.");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}