package hotel;

import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String name;
    private String address;
    private List<Room> rooms = new ArrayList<>();
    private List<Employee> staff = new ArrayList<>();

    public Hotel(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addRoom(Room room) {
        rooms.add(room);
    }

    public void addEmployee(Employee employee) {
        staff.add(employee);
    }

    public Room findAvailableRoom(RoomType type) {
        for (Room room : rooms) {
            if (room.getType() == type && room.isAvailable()) {
                return room;
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }
}
