package com.uni;

public class AttendanceRec {
    private String STID; //student addmission no
    private String S_name;//student name
    private String date;
    private String status;
    private String mBy; //marked by
    private String A_time; //arrival time
    private String D_time; //departure time

    public AttendanceRec(String STID, String S_name, String date, String status, String mBy, String A_time, String D_time) {
        this.STID = STID;
        this.S_name = S_name;
        this.date = date;
        this.status = status;
        this.mBy = mBy;
        this.A_time = A_time;
        this.D_time = D_time;

    }
    public String getSTID() { return STID; }
    public String getS_name() { return S_name; }
    public String getDate() { return date; }
    public String getStatus() { return status; }
    public String getMBy() { return mBy; }
    public String getA_time() { return A_time; }
    public String getD_time() { return D_time; }

    public void setStatus(String status) { this.status = status; }
    public void setD_time(String D_time) { this.D_time = D_time; }

    @Override
    public String toString() {
        return " Date: "+date+
                "|Student"+S_name+
                "| Status:"+ status+
                "| Arrival:"+ ( A_time !=null? A_time:"--:--") +
                "| Departure:" + ( D_time !=null? D_time:"--:--")+
                "| Marked By"+mBy;
    }

}
