package domain;

public class Booking {

    private Customer customer;
    private Room room;

    public Booking(Customer customer, Room room) {
        if (customer == null || room == null)
            throw new IllegalArgumentException("Customer and Room required");

        if (!room.isAvailable())
            throw new IllegalStateException("Room not available");

        this.customer = customer;
        this.room = room;
        room.book();
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }
}
