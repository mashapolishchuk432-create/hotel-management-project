package hotel;

public class Room {
    private int number;
    private RoomType type;
    private double pricePerNight;
    private boolean available = true;

    public Room(int number, RoomType type, double pricePerNight) {
        this.number = number;
        this.type = type;
        this.pricePerNight = pricePerNight;
    }

    public void book() {
        available = false;
    }
    public void release() {
        available = true;
    }

    public boolean isAvailable() {
        return available;
    }
    public double getPricePerNight() {
        return pricePerNight;
    }
    public RoomType getType() {
        return type;
    }
    public int getNumber() {
        return number;
    }
}
