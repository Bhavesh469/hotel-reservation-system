package domain;

public class Main {
    public static void main(String[] args) {

        Hotel hotel = new Hotel("City Hotel", "Karachi");

        Room r1 = new Room(101, 5000);
        Room r2 = new Room(102, 6000);

        hotel.addRoom(r1);
        hotel.addRoom(r2);

        Customer c1 = new Customer("Ali", "ali@gmail.com");

        Booking b1 = new Booking(c1, r1);

        System.out.println("Booking successful for: " + c1.getName());
    }
}
