import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Customer {
    private String name;
    private String mobile;
    private String email;
    private String city;
    private float age;

    public Customer(String name, String mobile, String email, String city, float age) {
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.city = city;
        this.age = age;
    }

    public Customer() {}

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public float getAge() {
        return age;
    }

    public void setAge(float age) {
        this.age = age;
    }

    public void insertCustomer(Scanner scanner) {
        System.out.print("Enter Customer Name: ");
        this.name = scanner.nextLine();

        System.out.print("Enter Customer Mobile: ");
        this.mobile = scanner.nextLine();

        System.out.print("Enter Customer Email: ");
        this.email = scanner.nextLine();

        System.out.print("Enter Customer City: ");
        this.city = scanner.nextLine();

        System.out.print("Enter Customer Age: ");
        this.age = Float.parseFloat(scanner.nextLine());

        DB.customers.add(this);
        System.out.println("Customer inserted successfully");
    }

    public void updateCustomer(Scanner scanner) {
        System.out.print("Find Customer By Name: ");
        String findName = scanner.nextLine();
        Customer customer = searchCustomerByName(findName);

        if (customer != null) {
            System.out.print("Enter Customer Name: ");
            customer.setName(scanner.nextLine());

            System.out.print("Enter Customer Mobile: ");
            customer.setMobile(scanner.nextLine());

            System.out.print("Enter Customer Email: ");
            customer.setEmail(scanner.nextLine());

            System.out.print("Enter Customer City: ");
            customer.setCity(scanner.nextLine());

            System.out.print("Enter Customer Age: ");
            customer.setAge(Float.parseFloat(scanner.nextLine()));

            System.out.println("Customer updated successfully.");
        } else {
            System.out.println("Customer not found.");
        }
    }

    public void deleteCustomer(Scanner scanner) {
        System.out.print("Find Customer By Name: ");
        String findName = scanner.nextLine();
        Customer customer = searchCustomerByName(findName);

        if (customer != null) {
            DB.customers.remove(customer);
            System.out.println("Customer deleted successfully.");
        } else {
            System.out.println("Customer not found.");
        }
    }

    public static Customer searchCustomerByName(String name) {
        for (Customer customer : DB.customers) {
            if (customer.getName().equalsIgnoreCase(name)) {
                return customer;
            }
        }
        return null;
    }

    public static void viewAllCustomers() {
        for (Customer customer : DB.customers) {
            System.out.println(customer);
        }
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", mobile='" + mobile + '\'' +
                ", email='" + email + '\'' +
                ", city='" + city + '\'' +
                ", age=" + age +
                '}';
    }
}
