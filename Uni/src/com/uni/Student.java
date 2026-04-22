package com.uni;

public class Student extends User {
    private int grade;
    private String admissionNo;


    public Student ( String admissionNo,String name,String password, int grade, String NIC) {
        super(admissionNo, name, password, "STUDENT", NIC);
        this.grade = grade;
        this.admissionNo = admissionNo;
    }
    public int getGrade() {return grade;}
    public String getAdmissionNo() {return admissionNo;}

    public boolean hasNIC(){
        return NIC != null && !NIC.equalsIgnoreCase("N/A")
                && !NIC.isBlank();
    }

    @Override
    public void DB() {
        System.out.println("==================================");
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("        STUDENT DASHBOARD         ");
        System.out.println("    Welcome,"+ name);
        System.out.println("  Admission No  : " + admissionNo);
        System.out.println("  Grade         : " + grade);
        System.out.println("  NIC           : " + (hasNIC() ? NIC : "N/A"));
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("==================================");
    }
}
