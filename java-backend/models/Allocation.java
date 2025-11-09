package models;

import java.util.Date;

public class Allocation {
    private int allocationId;
    private String studentId;
    private String roomId;
    private Date allocationDate;
    private String semester;
    private String academicYear;
    private String status;
    private Date checkInDate;
    private Date checkOutDate;
    private double roomRent;
    private String paymentStatus;
    
    // Constructors
    public Allocation() {
        this.allocationDate = new Date();
        this.status = "Active";
        this.paymentStatus = "Pending";
    }
    
    public Allocation(String studentId, String roomId, String semester, String academicYear, double roomRent) {
        this();
        this.studentId = studentId;
        this.roomId = roomId;
        this.semester = semester;
        this.academicYear = academicYear;
        this.roomRent = roomRent;
    }
    
    // Getters and Setters
    public int getAllocationId() {
        return allocationId;
    }
    
    public void setAllocationId(int allocationId) {
        this.allocationId = allocationId;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getRoomId() {
        return roomId;
    }
    
    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }
    
    public Date getAllocationDate() {
        return allocationDate;
    }
    
    public void setAllocationDate(Date allocationDate) {
        this.allocationDate = allocationDate;
    }
    
    public String getSemester() {
        return semester;
    }
    
    public void setSemester(String semester) {
        this.semester = semester;
    }
    
    public String getAcademicYear() {
        return academicYear;
    }
    
    public void setAcademicYear(String academicYear) {
        this.academicYear = academicYear;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Date getCheckInDate() {
        return checkInDate;
    }
    
    public void setCheckInDate(Date checkInDate) {
        this.checkInDate = checkInDate;
    }
    
    public Date getCheckOutDate() {
        return checkOutDate;
    }
    
    public void setCheckOutDate(Date checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
    
    public double getRoomRent() {
        return roomRent;
    }
    
    public void setRoomRent(double roomRent) {
        this.roomRent = roomRent;
    }
    
    public String getPaymentStatus() {
        return paymentStatus;
    }
    
    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    
    // Business methods
    public boolean isActive() {
        return "Active".equals(status);
    }
    
    public boolean isPaymentComplete() {
        return "Paid".equals(paymentStatus);
    }
    
    public double getOutstandingAmount() {
        return isPaymentComplete() ? 0.0 : roomRent;
    }
    
    public long getDaysSinceAllocation() {
        if (allocationDate == null) return 0;
        return (System.currentTimeMillis() - allocationDate.getTime()) / (1000 * 60 * 60 * 24);
    }
    
    @Override
    public String toString() {
        return "Allocation{" +
                "allocationId=" + allocationId +
                ", studentId='" + studentId + '\'' +
                ", roomId='" + roomId + '\'' +
                ", semester='" + semester + '\'' +
                ", academicYear='" + academicYear + '\'' +
                ", status='" + status + '\'' +
                ", paymentStatus='" + paymentStatus + '\'' +
                '}';
    }
}