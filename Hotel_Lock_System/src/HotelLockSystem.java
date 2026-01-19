package mult;

class Guest extends Thread {
    private Hotel hotel;

    Guest(Hotel hotel, String name) {
        super(name);
        this.hotel = hotel;
    }

    public void run() {
        hotel.bookRoom(getName());
    }
}

class Hotel {
    // Only one guest can book at a time
    public synchronized void bookRoom(String guestName) {
        System.out.println(guestName + " entered the hotel");
        try {
            Thread.sleep(2000); // Simulate stay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(guestName + " checked out");
    }
}

public class HotelLockSystem {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();

        Guest g1 = new Guest(hotel, "Guest-1");
        Guest g2 = new Guest(hotel, "Guest-2");
        Guest g3 = new Guest(hotel, "Guest-3");

        g1.start();
        g2.start();
        g3.start();
    }
}

