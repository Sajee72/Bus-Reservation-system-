import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bus {
    private String busNumber;
    private int totalSeats;
    private String startingPoint;
    private String endingPoint;
    private LocalTime startingTime;
    private double fare;
    private List<ReservationEntry> reservations;
    private Queue waitingList;

    public Bus(String busNumber, int totalSeats, String startingPoint, String endingPoint, LocalTime startingTime, double fare) {
        this.busNumber = busNumber;
        this.totalSeats = totalSeats;
        this.startingPoint = startingPoint;
        this.endingPoint = endingPoint;
        this.startingTime = startingTime;
        this.fare = fare;
        this.reservations = new ArrayList<>();
        this.waitingList = new Queue();
    }

    public Bus() {
        this.reservations = new ArrayList<>();
        this.waitingList = new Queue();
    }

    // Getters and setters
    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public String getStartingPoint() {
        return startingPoint;
    }

    public void setStartingPoint(String startingPoint) {
        this.startingPoint = startingPoint;
    }

    public String getEndingPoint() {
        return endingPoint;
    }

    public void setEndingPoint(String endingPoint) {
        this.endingPoint = endingPoint;
    }

    public LocalTime getStartingTime() {
        return startingTime;
    }

    public void setStartingTime(LocalTime startingTime) {
        this.startingTime = startingTime;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public List<ReservationEntry> getReservations() {
        return reservations;
    }

    public void setReservations(List<ReservationEntry> reservations) {
        this.reservations = reservations;
    }

    public Queue getWaitingList() {
        return waitingList;
    }

    public void setWaitingList(Queue waitingList) {
        this.waitingList = waitingList;
    }

    public void insertBus(Scanner scanner) {
        System.out.print("Enter Bus Number: ");
        this.busNumber = scanner.nextLine();

        System.out.print("Enter Total Seats: ");
        this.totalSeats = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Starting Point: ");
        this.startingPoint = scanner.nextLine();

        System.out.print("Enter Ending Point: ");
        this.endingPoint = scanner.nextLine();

        System.out.print("Enter Starting Time (HH:mm): ");
        this.startingTime = LocalTime.parse(scanner.nextLine());

        System.out.print("Enter Fare: ");
        this.fare = Double.parseDouble(scanner.nextLine());

        DB.buses.add(this);
        System.out.println("Bus inserted successfully.");
    }

    public void updateBus(Scanner scanner) {
        System.out.print("Enter Bus Number to update: ");
        String findBusNumber = scanner.nextLine();
        Bus bus = searchBusByNumber(findBusNumber);

        if (bus != null) {
            System.out.print("Enter Bus Number: ");
            bus.setBusNumber(scanner.nextLine());

            System.out.print("Enter Total Seats: ");
            bus.setTotalSeats(Integer.parseInt(scanner.nextLine()));

            System.out.print("Enter Starting Point: ");
            bus.setStartingPoint(scanner.nextLine());

            System.out.print("Enter Ending Point: ");
            bus.setEndingPoint(scanner.nextLine());

            System.out.print("Enter Starting Time (HH:mm): ");
            bus.setStartingTime(LocalTime.parse(scanner.nextLine()));

            System.out.print("Enter Fare: ");
            bus.setFare(Double.parseDouble(scanner.nextLine()));

            System.out.println("Bus updated successfully.");
        } else {
            System.out.println("Bus not found.");
        }
    }

    public void deleteBus(Scanner scanner) {
        System.out.print("Enter Bus Number to delete: ");
        String findBusNumber = scanner.nextLine();
        Bus bus = searchBusByNumber(findBusNumber);

        if (bus != null) {
            DB.buses.remove(bus);
            System.out.println("Bus deleted successfully.");
        } else {
            System.out.println("Bus not found.");
        }
    }

    public static Bus searchBusByNumber(String busNumber) {
        for (Bus bus : DB.buses) {
            if (bus.getBusNumber().equalsIgnoreCase(busNumber)) {
                return bus;
            }
        }
        return null;
    }

    public static void viewAllBuses() {
        for (Bus bus : DB.buses) {
            System.out.println(bus);
        }
    }

    public void bookReservation(Scanner scanner) {
        System.out.print("Enter Customer Name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter Seat Number: ");
        int seatNumber = Integer.parseInt(scanner.nextLine());

        ReservationEntry reservation = new ReservationEntry(customerName, LocalDateTime.now(), seatNumber);

        if (reservations.size() < totalSeats) {
            reservations.add(reservation);
            System.out.println("Reservation booked successfully.");
        } else {
            waitingList.enqueue(reservation);
            System.out.println("Bus is full. Added to waiting list.");
        }
    }

    private void promoteFromWaitingList() {
        if (!waitingList.isEmpty()) {
            ReservationEntry nextReservation = waitingList.dequeue();
            if (reservations.size() < totalSeats) {
                reservations.add(nextReservation);
                System.out.println("Promoted " + nextReservation.getCustomerName() + " from waiting list.");
            } else {
                System.out.println("No available seats to promote from the waiting list.");
            }
        }
    }

    @Override
    public String toString() {
        return "Bus{" +
                "busNumber='" + busNumber + '\'' +
                ", totalSeats=" + totalSeats +
                ", startingPoint='" + startingPoint + '\'' +
                ", endingPoint='" + endingPoint + '\'' +
                ", startingTime=" + startingTime +
                ", fare=" + fare +
                '}';
    }
}
