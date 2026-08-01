package control;

import adt.*;
import boundary.HousekeepingUI;
import dao.HousekeepingDAO;
import entity.*;
import utility.MessageUI;

/**
 * Controller class executing the Housekeeping log, status tracking, and
 * rollback operations.
 * Stub implementation: Place your custom Housekeeping and Task Log here.
 */
public class HousekeepingController {
    private HousekeepingUI housekeepingUI = new HousekeepingUI();

    //cleaningQueue is a queue of Housekeeping tasks, each representing a room cleaning task with its status and details.
    private QueueInterface<Housekeeping> cleaningQueue; 
    private HousekeepingDAO housekeepingDAO= new HousekeepingDAO();

    //constructor
    public HousekeepingController(){
        cleaningQueue = housekeepingDAO.retrieveFromFile();
    }

    //runHousekeeping() - main loop for housekeeping operations, displaying menu and handling user choices.
    public void runHousekeeping(){
        int housekeepingChoice = 0;
        do{
            housekeepingChoice = housekeepingUI.displayHouseKeepingMenu();
            switch(housekeepingChoice){
            case 1:
                addCleaningTask();
                break;
            case 2:
                viewPendingTask();
                break;
            case 3:
                updateRoomStatus();
                break;
            case 4:
                handleLateCheckout();
                break;
            case 5:
                generateReport();
                break;
            case 0:
                System.out.println("Returning...");
                break;
            default:
                MessageUI.displayInvalidChoiceMessage();
            }

            // if (housekeepingChoice != 0) {
            //     housekeepingUI.promptEnterToContinue();
            // }

        } while (housekeepingChoice != 0);
    }

    //generateNextTaskID() - generates the next unique task ID based on the highest existing task ID in the queue.
    public String generateNextTaskID(QueueInterface<Housekeeping> queue) {
        int highestNumber = 0;
        QueueInterface<Housekeeping> tempQueue = new LinkedQueue<>();

        while (!queue.isEmpty()) {
            Housekeeping task = queue.dequeue();
            if (task != null && task.getTaskID() != null && task.getTaskID().matches("T\\d+")) {
                int currentNumber = Integer.parseInt(task.getTaskID().substring(1));
                if (currentNumber > highestNumber) {
                    highestNumber = currentNumber;
                }
            }
            tempQueue.enqueue(task);
        }

        //restore original queue
        while (!tempQueue.isEmpty()) {
            queue.enqueue(tempQueue.dequeue());
        }

        return String.format("T%03d", highestNumber + 1);
    }

    //addCleaningTask() - when having a new checkout room and it will add into thi part(enqueue)
    public void addCleaningTask(){
        Housekeeping task = housekeepingUI.inputCleaningTask(); //will get roomNumber, staffAssigned, roomPriority from user input

        String taskID = generateNextTaskID(cleaningQueue);
        task.setTaskID(taskID); // set the generated task ID to the new task

        cleaningQueue.enqueue(task); // add task to the queue

        housekeepingDAO.saveCleaningToFile(cleaningQueue);

        System.out.println("\nCleaning task added successfully.");
        System.out.println(task);

    }

    //viewPendingTask() - displays all pending cleaning tasks assigned to a specific staff member.
    private void viewPendingTask(){
        String staffName = displayStaffList();

        if(staffName == null){
            return;
        }

        showStaffTasks(staffName);
    }

    //updateRoomStatus() - updates the cleaning status of a specific task based on task ID and staff name.
    private void updateRoomStatus(){
        String staffName = displayStaffList();

        if(staffName == null){
            return;
        }

        Housekeeping task = selectStaffTasks(staffName);

        if(task == null){
            return;
        }

        updateStatus(task);

        housekeepingDAO.saveCleaningToFile(cleaningQueue);

        System.out.println("\nStatus updated successfully.");
        System.out.println(task);

    }

    private void updateStatus(Housekeeping task){

        if(task.getCleaningStatus().equals("Dirty")){

            task.setCleaningStatus("Cleaning In Progress");

        }
        else if(task.getCleaningStatus().equals("Cleaning In Progress")){

            task.setCleaningStatus("Inspected");

        }
        else if(task.getCleaningStatus().equals("Inspected")){

            task.setCleaningStatus("Ready for Check-In");

        }
        else{

            System.out.println("Task already completed.");

        }

    }

    //displayStaffList() - displays a list of unique staff members from the cleaning queue and allows the user to select one.
    private String displayStaffList(){
        QueueInterface<Housekeeping> tempQueue = new LinkedQueue<>();
        String[] staffList = new String[50];

        int count = 0;

        while(!cleaningQueue.isEmpty()){
            Housekeeping task = cleaningQueue.dequeue();
            String staff = task.getStaffAssigned();
            boolean exist = false;

            for(int i=0;i<count;i++){
                if(staffList[i].equals(staff)){
                    exist = true;
                    break;
                }
            }

            if(!exist){
                staffList[count] = staff;
                count++;
            }

            tempQueue.enqueue(task);

        }

        while(!tempQueue.isEmpty()){
            cleaningQueue.enqueue(tempQueue.dequeue());
        }

        if(count==0){
            System.out.println("No staff found.");
            return null;
        }

        System.out.println("\n===== Staff List =====");
        for(int i=0;i<count;i++){
            System.out.println((i+1)+". "+staffList[i]);
        }

        int choice = housekeepingUI.inputStaffChoice();
        if(choice<1 || choice>count){
            System.out.println("Invalid choice.");
            return null;
        }

        return staffList[choice-1];
    }

    private void showStaffTasks(String staffName){

        QueueInterface<Housekeeping> tempQueue = new LinkedQueue<>();

        boolean found = false;

        System.out.println("\n===== " + staffName + "'s Pending Tasks =====");

        while(!cleaningQueue.isEmpty()){

            Housekeeping task = cleaningQueue.dequeue();

            if(task.getStaffAssigned().equals(staffName)){
                System.out.println(task);
                found = true;
            }

            tempQueue.enqueue(task);
        }

        while(!tempQueue.isEmpty()){
            cleaningQueue.enqueue(tempQueue.dequeue());
        }

        if(!found){
            System.out.println("No pending tasks.");
        }
    }
    private Housekeeping selectStaffTasks(String staffName){
        QueueInterface<Housekeeping> tempQueue = new LinkedQueue<>();

        Housekeeping[] taskList = new Housekeeping[50];

        int count = 0;

        System.out.println("\n===== "+staffName+"'s Pending Tasks =====");

        while(!cleaningQueue.isEmpty()){
            Housekeeping task = cleaningQueue.dequeue();

            if(task.getStaffAssigned().equals(staffName)){
                taskList[count] = task;
                System.out.println((count+1)+". "+task);
                count++;
            }
            tempQueue.enqueue(task);
        }

        while(!tempQueue.isEmpty()){
            cleaningQueue.enqueue(tempQueue.dequeue());
        }

        if(count==0){
            System.out.println("No task found.");
            return null;
        }

        int choice = housekeepingUI.inputTaskChoice();

        if(choice<1 || choice>count){
            System.out.println("Invalid choice.");
            return null;
        }

        return taskList[choice-1];
    }

    private void handleLateCheckout(){
        //
    }
    private void generateReport(){
        //
    }

    

    
 

    // //processCleaningTask()
    // public Housekeeping processCleaningTask(){
    //     Housekeeping task = null;

    //     if(!cleaningQueue.isEmpty()){
    //         task=cleaningQueue.dequeue();
    //         housekeepingDAO.saveToFile(cleaningQueue);
    //     }
    //     return task;
    // }
    // //viewPendingTask()
    // //updateStatus() - add one more validateStatusTransition() ||if(valid)uodate else rollback
    // // - roomNumber, status
    // //create an temporary queue to view
    // public boolean updateRoomStatus(String roomNumber, String newStatus){
    //     boolean updated = false;

    //     QueueInterface<Housekeeping> tempQueue = new LinkedQueue<>();

    //     while(!cleaningQueue.isEmpty()) {
    //     Housekeeping task = cleaningQueue.dequeue();
    //     if(task.getRoomNumber().equals(roomNumber)) {
    //         if(validateStatusTransition(task.getCleaningStatus(), newStatus)) {
    //             task.setCleaningStatus(newStatus);
    //             updated = true;
    //         }
    //     }

    //     tempQueue.enqueue(task);
    // }


    // cleaningQueue = tempQueue;
    // housekeepingDAO.saveToFile(cleaningQueue);
    // return updated;

    // }

    // private boolean validateStatusTransition(String currentStatus, String newStatus){
    //     switch(currentStatus){
    //         case "Dirty":
    //             return newStatus.equals("Cleaning In Progress");
    //         case "Cleaning In Progress":
    //             return newStatus.equals("Inspected");
    //         case "Inspected":
    //             return newStatus.equals("Ready for Check-In");
    //         case "Ready for Check-In":
    //             return false;
    //         default:
    //             return false;
    //     }
    // }
    // //generateReport()
    // //handleLateCheckout
}
