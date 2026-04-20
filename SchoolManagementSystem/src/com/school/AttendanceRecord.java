package com.school;

public class AttendanceRecord {

    // Status options: PRESENT, ABSENT, LATE_ARRIVAL, EARLY_DEPARTURE
    private String studentId;
    private String studentName;
    private String date;
    private String status;
    private String markedBy;
    private String arrivalTime;   // HH:mm format  e.g. "07:45"
    private String departureTime; // HH:mm format  e.g. "13:10"

    public AttendanceRecord(String studentId, String studentName, String date,
                            String status, String markedBy,
                            String arrivalTime, String departureTime) {
        this.studentId     = studentId;
        this.studentName   = studentName;
        this.date          = date;
        this.status        = status;
        this.markedBy      = markedBy;
        this.arrivalTime   = arrivalTime;
        this.departureTime = departureTime;
    }

    public String getStudentId()    { return studentId; }
    public String getStudentName()  { return studentName; }
    public String getDate()         { return date; }
    public String getStatus()       { return status; }
    public String getMarkedBy()     { return markedBy; }
    public String getArrivalTime()  { return arrivalTime; }
    public String getDepartureTime(){ return departureTime; }

    // Status can be updated when departure is recorded
    public void setStatus(String status)              { this.status = status; }
    public void setDepartureTime(String departureTime){ this.departureTime = departureTime; }

    @Override
    public String toString() {
        return "  Date: " + date +
                " | Student: " + studentName +
                " | Status: " + status +
                " | Arrival: " + (arrivalTime   != null ? arrivalTime   : "--:--") +
                " | Departure: "+(departureTime != null ? departureTime : "--:--") +
                " | By: " + markedBy;
    }
}