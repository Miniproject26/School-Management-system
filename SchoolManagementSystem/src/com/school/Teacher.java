package com.school;

public class Teacher extends User {

    private String subject;
    private String admissionNumber;

    // Sectional Head fields
    // A teacher can be appointed as head of PRIMARY, MIDDLE, or UPPER section
    private boolean isSectionalHead;
    private String  section; // "PRIMARY", "MIDDLE", "UPPER", or null

    public Teacher(String admissionNumber, String name, String password,
                   String subject, String nicNumber) {
        super(admissionNumber, name, password, "TEACHER", nicNumber);
        this.admissionNumber = admissionNumber;
        this.subject         = subject;
        this.isSectionalHead = false;
        this.section         = null;
    }

    public String  getSubject()         { return subject; }
    public String  getAdmissionNumber() { return admissionNumber; }
    public boolean isSectionalHead()    { return isSectionalHead; }
    public String  getSection()         { return section; }

    // Called by AdminService when appointing a sectional head
    public void appointAsSectionalHead(String section) {
        this.isSectionalHead = true;
        this.section         = section.toUpperCase();
    }

    // Called when removing from sectional head role
    public void removeFromSectionalHead() {
        this.isSectionalHead = false;
        this.section         = null;
    }

    @Override
    public void showDashboard() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║       TEACHER DASHBOARD          ║");
        System.out.println("║  Welcome, " + name);
        System.out.println("║  Admission No : " + admissionNumber);
        System.out.println("║  Subject      : " + subject);
        if (isSectionalHead)
            System.out.println("║  Role         : " + section + " SECTIONAL HEAD");
        System.out.println("╚══════════════════════════════════╝");
    }

    @Override
    public String toString() {
        return "[TEACHER] ID: " + userId +
                " | Name: " + name +
                " | Subject: " + subject +
                " | NIC: " + (nicNumber != null ? nicNumber : "N/A") +
                (isSectionalHead ? " | HEAD OF: " + section : "");
    }
}