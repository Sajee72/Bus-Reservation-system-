import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class DB {
    public static List<Customer> customers = new ArrayList<>();
    public static List<Bus> buses = new ArrayList<>();

    public static void DBFK(){
        customers.add(new Customer("customer1", "987897", "customer1@gmail", "Batticaloa", 32));
        customers.add(new Customer("customer2", "7687698", "customer2@gmail", "Colombo", 22));
        customers.add(new Customer("customer3", "976550", "customer3@gmail", "Batticaloa", 54));

        buses.add(new Bus("f567", 34, "Batticaoa", "Colombo", LocalTime.of(10,30),500));

    }
}