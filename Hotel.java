package domain;

import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private String name;
    private String location;
    private List<Room> rooms;

    public Hotel(String name, String location) {
        if (name == null || name.isEmpty())
            throw new IllegalArgumentException("Hotel name cannot be empty");

        if (location == null || location.isEmpty())
            throw new IllegalArgumentException("Location cannot be empty");

        this.name = name;
        this.location = location;
        this.rooms = new ArrayList<>();
    }

    public void addRoom(Room room) {
        if (room == null)
            throw new IllegalArgumentException("Room cannot be null");

        rooms.add(room);
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public String getName() {
        return name;
    }
}
