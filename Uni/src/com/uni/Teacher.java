package com.uni;

public class Teacher extends User {

    private String subject;
    private String admissionNo;
    private boolean SectionHead;
    private String Section;

    public Teacher(String admissionNo, String name, String password, String subject, String NIC){
        super(admissionNo, name, password, "TEACHER", NIC);
        this.admissionNo = admissionNo;
        this.subject = subject;
        this.SectionHead = false;
        this.Section = null;
    }

    public String getSubject() { return subject;}
    public String getAdmissionNo() { return admissionNo; }
    public boolean SectionHead() { return SectionHead; }
    public String getSection() { return Section; }

    public void appointedSectionalHead(String section) {
        this.SectionHead = true;
        this.Section = section.toUpperCase();
    }

    public void removeSectionalHead(){
        this.SectionHead = false;
        this.Section = null;
    }

    @Override
    public void DB(){
        System.out.println("==================================");
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("       TEACHER DASHBOARD          ");
        System.out.println("    Welcome, " + name);
        System.out.println("  Admission No : " + admissionNo);
        System.out.println("  Subject      : " + subject);
        if (SectionHead)
            System.out.println("  Role         : " + Section + " SECTIONAL HEAD");
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("==================================");
    }

    @Override
    public String toString(){
        return "[TEACHER] ID: " + admissionNo + " | Name: " + name + " | Subject: " + subject;
    }
}