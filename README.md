## Hotel Lock System Simulator

Java multithreading project using synchronized method.

### About Project
This project simulates guests booking rooms in a hotel.
Each guest runs in a separate thread, and only one guest can book a room at a time.
Other guests wait until the room becomes available.

### Concepts Used
- Thread
- synchronized
- Multithreading
- Thread coordination

### How It Works
- Multiple guest threads are created
- Each guest calls the synchronized `bookRoom()` method
- Only one guest can book a room at a time
- Others wait until the method is free

### How to Run
javac HotelLockSystem.java
java HotelLockSystem

### Sample Output
Guest-1 entered the hotel
Guest-1 checked out
Guest-2 entered the hotel
Guest-2 checked out
Guest-3 entered the hotel
Guest-3 checked out

### 👩‍💻 Author
Sakshi
