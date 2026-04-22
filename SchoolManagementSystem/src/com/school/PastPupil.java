package com.school;

public class PastPupil extends User {

    private int    graduationYear;
    private String admissionNumber;
    private String previousRole; // "STUDENT" or "TEACHER"

    public PastPupil(String admissionNumber, String name, String password,
                     int graduationYear, String nicNumber, String previousRole) {
        super(admissionNumber, name, password, "PASTPUPIL", nicNumber);
        this.graduationYear  = graduationYear;
        this.admissionNumber = admissionNumber;
        this.previousRole    = previousRole;
    }

    public int    getGraduationYear()  { return graduationYear; }
    public String getAdmissionNumber() { return admissionNumber; }
    public String getPreviousRole()    { return previousRole; }

    @Override
    public void showDashboard() {
        System.out.println("\n==============================");
        System.out.println("  PAST PUPIL PORTAL");
        System.out.println("  Welcome back, " + name);
        System.out.println("  Admission No  : " + admissionNumber);
        System.out.println("  Graduated     : " + graduationYear);
        System.out.println("  Previous Role : " + previousRole);
        System.out.println("==============================");
    }
}