package entity;

import java.io.Serializable;

//Entity class representing a logged housekeeping room cleaning status change.
public class Housekeeping implements Serializable {
    private String roomNumber;
    private String taskID;
    private String cleaningStatus;
    private String staffAssigned;
    private String roomPriority;

    public Housekeeping() {
    }

    public Housekeeping(String roomNumber, String taskID, String cleaningStatus, String staffAssigned, String roomPriority) {
        this.roomNumber = roomNumber;
        this.taskID = taskID;
        this.cleaningStatus = cleaningStatus;
        this.staffAssigned = staffAssigned;
        this.roomPriority = roomPriority;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void setTaskID(String taskID){
        this.taskID = taskID;
    }

    public void setCleaningStatus(String cleaningStatus){
        this.cleaningStatus = cleaningStatus;
    }

    public void setStaffAssigned(String staffAssigned){
        this.staffAssigned = staffAssigned;
    }

    public void setRoomPriority(String roomPriority){
        this.roomPriority = roomPriority;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getTaskID(){
        return taskID;
    }

    public String getCleaningStatus(){
        return cleaningStatus;
    }

    public String getStaffAssigned(){
        return staffAssigned;
    }

    public String getRoomPriority(){
        return roomPriority;
    }

    @Override
    public String toString() {
        return String.format("Room: %-5s TaskID: %-5s Cleaning Status: %-15s Staff Assigned: %-20s Room Priority: %-15s",
                roomNumber,taskID, cleaningStatus, staffAssigned, roomPriority );
    }
}
