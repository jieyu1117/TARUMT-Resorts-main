package boundary;

import java.util.Scanner;

import entity.Housekeeping;


/**
 * Boundary class handling user interaction for housekeeping task logs and
 * status changes.
 * Stub implementation.
 */
public class HousekeepingUI {
    private Scanner scanner = utility.InputHelper.getScanner();


    public int displayHouseKeepingMenu() {
        System.out.println("\n============ HOUSEKEEPING & TASK LOG ============");
        System.out.println("1. Add Cleaning Task");
        System.out.println("2. View Pending Task");
        System.out.println("3. Update Room Status");
        System.out.println("4. Handle Late Check-Out");
        System.out.println("5. Generates Reports");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
        
        int housekeepingChoice = -1;
        if (scanner.hasNextInt()) {
            housekeepingChoice = scanner.nextInt();
        }
        scanner.nextLine(); // Consume remaining newline
        System.out.println();
        return housekeepingChoice;
    }

    public String inputRoomNumber(){
        System.out.print("Enter Room Number: ");
        String roomNumber = scanner.nextLine();
        return roomNumber;
    }

    public String inputStaffAssigned() {
        System.out.print("Enter Staff Assigned: ");
        String staffAssigned = scanner.nextLine();
        return staffAssigned;
    }

    public String inputRoomPriority() {
        System.out.print("Enter Room Priority: ");
        String roomPriority = scanner.nextLine();
        return roomPriority;
    }

    public Housekeeping inputCleaningTask(){

        String roomNumber = inputRoomNumber();
        String staffAssigned = inputStaffAssigned();
        String roomPriority = inputRoomPriority();

        return new Housekeeping(
            roomNumber,
            null,
            "Dirty",
            staffAssigned,
            roomPriority
        );
    }

    public int inputStaffChoice() {

        System.out.print("Select Staff: ");

        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter again: ");
            scanner.next();
        }

        int choice = scanner.nextInt();
        scanner.nextLine();

        return choice;
    }

    public int inputTaskChoice() {

        System.out.print("Select Task: ");

        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter again: ");
            scanner.next();
        }

        int choice = scanner.nextInt();
        scanner.nextLine();

        return choice;
    }

    public int inputStatusChoice() {

        System.out.println("\n===== Select New Status =====");
        System.out.println("1. Cleaning In Progress");
        System.out.println("2. Inspected");
        System.out.println("3. Ready for Check-In");
        System.out.print("Enter your choice: ");

        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Enter again: ");
            scanner.next();
        }

        int choice = scanner.nextInt();
        scanner.nextLine();

        return choice;
    }
            

    // //when user checkout will add here can connect with walk-in module
    // public Housekeeping inputAddCleaningTask(){
    //     System.out.println("=====Cleaning Task======");
    //     System.out.print("Enter Room Number: ");
    //     String roomNumber = scanner.nextLine();

    //     System.out.print("Task ID:");
    //     // system auto generate later
    //     String taskID = "T001";

    //     System.out.print("Cleaning Status: ");
    //     // default status when checkout
    //     String cleaningStatus = "Dirty";

    //     System.out.print("Enter the staff assigned: ");
    //     String staffAssigned = scanner.nextLine();
    //     //if staff = Ali then this task will go to record Ali else staff=Mandy then this record will go to record Mandy, else all are not match the staff name will invalid

    //     System.out.print("Enter the room priority: ");
    //     String roomPriority = scanner.nextLine();
    //     //if roompriority = normal then queuenormal else roompriority is high then queuehigh which is need to do first
        
    //     return new Housekeeping(roomNumber, taskID, cleaningStatus, staffAssigned, roomPriority);
    // }

    // public void promptEnterToContinue() {
    //     System.out.print("\nPress ENTER to continue...");
    //     scanner.nextLine();
    // }

    public static void main(String[] args){
        control.HousekeepingController controller = new control.HousekeepingController();
        controller.runHousekeeping();
    }
}
