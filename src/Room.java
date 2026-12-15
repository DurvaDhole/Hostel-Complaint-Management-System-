
public class Room {

    private int roomNo;
    private int studentCount;
    private int capacity;
    private int occupiedbeds;
    private int floorNo;

    public Room() {
    }

    public Room(int roomNo, int studentCount, int capacity, int occupiedBeds, int floorNo) {

        this.roomNo = roomNo;
        this.studentCount = studentCount;
        this.capacity = capacity;
        this.occupiedbeds = occupiedBeds;
        this.floorNo = floorNo;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(int roomNo) {
        this.roomNo = roomNo;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getOccupiedbeds() {
        return occupiedbeds;
    }

    public void setOccupiedbeds(int occupiedbeds) {
        this.occupiedbeds = occupiedbeds;
    }

    public int getFloorNo() {
        return floorNo;
    }

    public void setFloorNo(int floorNo) {
        this.floorNo = floorNo;
    }

    public void display1() {

        System.out.println("Room ID:" + roomNo);
        System.out.println("Capacity:" + capacity);
        System.out.println("Occupied beds:" + occupiedbeds);
        System.out.println("Floor no:" + floorNo);
        System.out.println("Student Count:" + studentCount);
    }

    public void display() {
        display1();
    }
}
