
import java.util.Scanner;
import java.util.ArrayList;

public class Execution {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Complaint> complaints = new ArrayList<>();

        System.out.println("--- WELCOME TO HOSTEL COMPLAINT MANAGEMENT SYSTEM ---");

        while (true) {

            System.out.println("\n1. Add Complaint");
            System.out.println("2. Find Complaint");
            System.out.println("3. Remove Complaint");
            System.out.println("4. Display All Complaints");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");

            String choice = sc.next();

            if (choice.equalsIgnoreCase("q")) {
                System.out.println("Exiting from the system. Goodbye!");
                break;
            }

            switch (choice) {

            case "1":

                System.out.println("Enter Complainant ID:");
                int cid = sc.nextInt();
                sc.nextLine();

                System.out.println("Enter Student Name:");
                String name = sc.nextLine();

                System.out.println("Enter Email:");
                String email = sc.nextLine();

                System.out.println("Enter Phone Number:");
                long phone = sc.nextLong();

                Complainant c1 = new Complainant(cid, name, email, phone);

                System.out.println("Enter Room ID:");
                int rid = sc.nextInt();

                sc.nextLine();

                System.out.println("Enter Room Number:");
                String roomNo = sc.nextLine();

                System.out.println("Enter Room Capacity:");
                int capacity = sc.nextInt();

                System.out.println("Enter Occupied Beds:");
                int occupied = sc.nextInt();

                Room r1 = new Room(rid, occupied, capacity, occupied, 0);

                System.out.println("Enter Complaint ID:");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.println("Enter Complaint Type:");
                String type = sc.nextLine();

                System.out.println("Enter Description:");
                String desc = sc.nextLine();

                Complaint c = new Complaint(id, name, roomNo, type, desc, c1, r1);

                complaints.add(c);

                System.out.println("Complaint added successfully!");

                break;

            case "2":

                System.out.println("Enter Complaint ID to find:");
                int searchId = sc.nextInt();

                boolean found = false;

                for (Complaint obj : complaints) {

                    if (obj.getComplaintId() == searchId) {
                        obj.displayComplaint();
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Complaint not found!");
                }

                break;

            case "3":

                System.out.println("Enter Complaint ID to remove:");
                int removeId = sc.nextInt();

                boolean removed = false;

                for (int i = 0; i < complaints.size(); i++) {

                    if (complaints.get(i).getComplaintId() == removeId) {

                        complaints.remove(i);
                        removed = true;

                        System.out.println("Complaint removed successfully!");
                        break;
                    }
                }

                if (!removed) {
                    System.out.println("Complaint not found!");
                }

                break;

            case "4":

                if (complaints.isEmpty()) {

                    System.out.println("No complaints available");

                } else {

                    for (Complaint obj : complaints) {

                        System.out.println("--------------------");
                        obj.displayComplaint();
                    }
                }

                break;

            case "5":

                System.out.println("Exiting from the system. Goodbye!");
                sc.close();
                return;

            default:

                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
