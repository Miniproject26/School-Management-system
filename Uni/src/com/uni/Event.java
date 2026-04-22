package com.uni;

public class Event {

    private String EID; //event ID
    private String Ename;
    private String date;
    private String des; //description
    private String org; // (organizer)name of the one who create the event

    public Event(String EID, String Ename, String date, String des, String org) {
        this.EID = EID;
        this.Ename = Ename;
        this.date = date;
        this.des = des;
        this.org = org;
    }

    public String getEID() { return EID;}
    public String getEname() { return Ename;}
    public String getDate() { return date; }
    public String getDes() { return des; }
    public String getOrg() { return org; }

    @Override
    public String toString() {
        return  "[ "+EID+"]"+Ename+
                "| Date :"+date+
                "| Organizer"+org;
    }
}
