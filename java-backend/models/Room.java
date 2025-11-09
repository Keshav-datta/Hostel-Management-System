package models;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private String roomId;
    private String hostelId;
    private int floorNumber;
    private String roomType;
    private int capacity;
    private int currentOccupancy;
    private double monthlyRent;
    private String status;
    private List<String> students;
    
    // Constructors
    public Room() {
        this.students = new ArrayList<>();
        this.currentOccupancy = 0;
        this.status = "vacant";
    }
    
    public Room(String roomId, String hostelId, int floorNumber, String roomType, int capacity, double monthlyRent) {
        this();
        this.roomId = roomId;
        this.hostelId = hostelId;
        this.floorNumber = floorNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.monthlyRent = monthlyRent;
    }
    
    // Getters and Setters
    public String getRoomId() {
        return roomId;
    }
    
    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }
    
    public String getHostelId() {
        return hostelId;
    }
    
    public void setHostelId(String hostelId) {
        this.hostelId = hostelId;
    }
    
    public int getFloorNumber() {
        return floorNumber;
    }
    
    public void setFloorNumber(int floorNumber) {
        this.floorNumber = floorNumber;
    }
    
    public String getRoomType() {
        return roomType;
    }
    
    public void setRoomType(String roomType) {
        this.roomType = roomType;
        // Update capacity based on room type
        switch (roomType.toLowerCase()) {
            case "single":
                this.capacity = 1;
                break;
            case "double":
                this.capacity = 2;
                break;
            case "triple":
                this.capacity = 3;
                break;
            case "quad":
                this.capacity = 4;
                break;
        }
    }
    
    public int getCapacity() {
        return capacity;
    }
    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    public int getCurrentOccupancy() {
        return currentOccupancy;
    }
    
    public void setCurrentOccupancy(int currentOccupancy) {
        this.currentOccupancy = currentOccupancy;
        updateStatus();
    }
    
    public double getMonthlyRent() {
        return monthlyRent;
    }
    
    public void setMonthlyRent(double monthlyRent) {
        this.monthlyRent = monthlyRent;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public List<String> getStudents() {
        return students;
    }
    
    public void setStudents(List<String> students) {
        this.students = students;
        this.currentOccupancy = students.size();
        updateStatus();
    }
    
    // Business methods
    public boolean isAvailable() {
        return currentOccupancy < capacity && !"maintenance".equals(status);
    }
    
    public boolean addStudent(String studentId) {
        if (isAvailable() && !students.contains(studentId)) {
            students.add(studentId);
            currentOccupancy++;
            updateStatus();
            return true;
        }
        return false;
    }
    
    public boolean removeStudent(String studentId) {
        if (students.remove(studentId)) {
            currentOccupancy--;
            updateStatus();
            return true;
        }
        return false;
    }
    
    private void updateStatus() {
        if ("maintenance".equals(status)) {
            return; // Maintenance status is set manually
        }
        
        if (currentOccupancy == 0) {
            status = "vacant";
        } else if (currentOccupancy < capacity) {
            status = "partially-occupied";
        } else {
            status = "occupied";
        }
    }
    
    public double getTotalRevenue() {
        return currentOccupancy * monthlyRent;
    }
    
    public int getAvailableBeds() {
        return capacity - currentOccupancy;
    }
    
    @Override
    public String toString() {
        return "Room{" +
                "roomId='" + roomId + '\'' +
                ", hostelId='" + hostelId + '\'' +
                ", floorNumber=" + floorNumber +
                ", roomType='" + roomType + '\'' +
                ", capacity=" + capacity +
                ", currentOccupancy=" + currentOccupancy +
                ", monthlyRent=" + monthlyRent +
                ", status='" + status + '\'' +
                '}';
    }
}