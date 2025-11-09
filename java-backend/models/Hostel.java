package models;

import java.util.ArrayList;
import java.util.List;

public class Hostel {
    private String hostelId;
    private String hostelName;
    private String address;
    private String wardenName;
    private String wardenContact;
    private int totalRooms;
    private int totalCapacity;
    private List<String> facilities;
    private String status;
    
    // Constructors
    public Hostel() {
        this.facilities = new ArrayList<>();
        this.status = "Active";
    }
    
    public Hostel(String hostelId, String hostelName, String address, String wardenName, String wardenContact) {
        this();
        this.hostelId = hostelId;
        this.hostelName = hostelName;
        this.address = address;
        this.wardenName = wardenName;
        this.wardenContact = wardenContact;
    }
    
    // Getters and Setters
    public String getHostelId() {
        return hostelId;
    }
    
    public void setHostelId(String hostelId) {
        this.hostelId = hostelId;
    }
    
    public String getHostelName() {
        return hostelName;
    }
    
    public void setHostelName(String hostelName) {
        this.hostelName = hostelName;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getWardenName() {
        return wardenName;
    }
    
    public void setWardenName(String wardenName) {
        this.wardenName = wardenName;
    }
    
    public String getWardenContact() {
        return wardenContact;
    }
    
    public void setWardenContact(String wardenContact) {
        this.wardenContact = wardenContact;
    }
    
    public int getTotalRooms() {
        return totalRooms;
    }
    
    public void setTotalRooms(int totalRooms) {
        this.totalRooms = totalRooms;
    }
    
    public int getTotalCapacity() {
        return totalCapacity;
    }
    
    public void setTotalCapacity(int totalCapacity) {
        this.totalCapacity = totalCapacity;
    }
    
    public List<String> getFacilities() {
        return facilities;
    }
    
    public void setFacilities(List<String> facilities) {
        this.facilities = facilities;
    }
    
    public void addFacility(String facility) {
        this.facilities.add(facility);
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    // Business methods
    public double getOccupancyRate(int occupiedRooms) {
        if (totalRooms == 0) return 0.0;
        return (double) occupiedRooms / totalRooms * 100;
    }
    
    public boolean isActive() {
        return "Active".equals(status);
    }
    
    public String getFullAddress() {
        return hostelName + ", " + address;
    }
    
    @Override
    public String toString() {
        return "Hostel{" +
                "hostelId='" + hostelId + '\'' +
                ", hostelName='" + hostelName + '\'' +
                ", wardenName='" + wardenName + '\'' +
                ", totalRooms=" + totalRooms +
                ", totalCapacity=" + totalCapacity +
                ", status='" + status + '\'' +
                '}';
    }
}