
public class Complaint {

    private int complaintId;
    private String roomNo;
    private String StudentName;
    private String complaintType;
    private String description;

    private Complainant complainant;
    private Room room;

    public Complaint() {
    }

    public Complaint(int complaintId, String StudentName, String roomNo,
            String complaintType, String description,
            Complainant complainant, Room room) {

        this.complaintId = complaintId;
        this.roomNo = roomNo;
        this.StudentName = StudentName;
        this.complaintType = complaintType;
        this.description = description;
        this.complainant = complainant;
        this.room = room;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public String getStudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public String getComplaintType() {
        return complaintType;
    }

    public void setComplaintType(String complaintType) {
        this.complaintType = complaintType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void displayComplaint() {

        System.out.println("ComplaintId:" + complaintId);
        System.out.println("Room no:" + roomNo);
        System.out.println("Student name:" + StudentName);
        System.out.println("Complaint Type:" + complaintType);
        System.out.println("Description:" + description);

        System.out.println("Complainant details:");
        complainant.display();

        System.out.println("Room details:");
        room.display1();
    }
}
