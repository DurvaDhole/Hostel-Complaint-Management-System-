
public class Complainant {

    private int complainantId;
    private String name;
    private String email;
    private long phone;

    public Complainant() {
    }

    public Complainant(int complainantId, String name, String email, long phone) {

        this.complainantId = complainantId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getComplainantId() {
        return complainantId;
    }

    public void setComplainantId(int complainantId) {
        this.complainantId = complainantId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public void display() {

        System.out.println("Complainant ID:" + complainantId);
        System.out.println("Student Name:" + name);
        System.out.println("Email:" + email);
        System.out.println("Phone:" + phone);
    }
}
