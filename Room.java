package domain;

public class Room {

    private int roomNumber;
    private double price;
    private boolean isAvailable;

    public Room(int roomNumber, double price) {
        if (roomNumber <= 0)
            throw new IllegalArgumentException("Invalid room number");

        if (price <= 0)
            throw new IllegalArgumentException("Price must be positive");

        this.roomNumber = roomNumber;
        this.price = price;
        this.isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void book() {
        if (!isAvailable)
            throw new IllegalStateException("Room already booked");

        isAvailable = false;
    }

    public void free() {
        isAvailable = true;
    }
}
