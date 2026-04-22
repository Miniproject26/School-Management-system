package com.school;

public class Student extends User {

    private int    grade;
    private String admissionNumber;
    // NIC can be null for students below grade 11
    // Guardian NIC is used as default password if student has no NIC

    public Student(String admissionNumber, String name, String password,
                   int grade, String nicNumber) {
        super(admissionNumber, name, password, "STUDENT", nicNumber);
        this.grade           = grade;
        this.admissionNumber = admissionNumber;
    }

    public int    getGrade()           { return grade; }
    public String getAdmissionNumber() { return admissionNumber; }

    // NIC is optional for students
    public boolean hasNic() {
        return nicNumber != null && !nicNumber.equalsIgnoreCase("N/A")
                && !nicNumber.isBlank();
    }

    @Override
    public void showDashboard() {
        System.out.println("\n==============================");
        System.out.println("  STUDENT DASHBOARD");
        System.out.println("  Welcome, " + name);
        System.out.println("  Admission No : " + admissionNumber);
        System.out.println("  Grade        : " + grade);
        System.out.println("  NIC          : " + (hasNic() ? nicNumber : "Not assigned"));
        System.out.println("==============================");
    }
}