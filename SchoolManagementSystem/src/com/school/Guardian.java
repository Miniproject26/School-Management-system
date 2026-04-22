package com.school;

public class Guardian {

    private String guardianId;    // Auto-generated
    private String studentId;     // Links to Student's admission number
    private String name;
    private String career;
    private String address;
    private String role;          // Mother, Father, Uncle, etc.
    private String telephoneNo;
    private String nicNumber;     // Guardian's NIC — used as student default password

    public Guardian(String guardianId, String studentId, String name,
                    String career, String address, String role,
                    String telephoneNo, String nicNumber) {
        this.guardianId   = guardianId;
        this.studentId    = studentId;
        this.name         = name;
        this.career       = career;
        this.address      = address;
        this.role         = role;
        this.telephoneNo  = telephoneNo;
        this.nicNumber    = nicNumber;
    }

    public String getGuardianId()  { return guardianId; }
    public String getStudentId()   { return studentId; }
    public String getName()        { return name; }
    public String getCareer()      { return career; }
    public String getAddress()     { return address; }
    public String getRole()        { return role; }
    public String getTelephoneNo() { return telephoneNo; }
    public String getNicNumber()   { return nicNumber; }

    @Override
    public String toString() {
        return "\n  ── Guardian Record ─────────────────────" +
                "\n  Guardian ID : " + guardianId +
                "\n  Student ID  : " + studentId +
                "\n  Name        : " + name +
                "\n  Role        : " + role +
                "\n  Career      : " + career +
                "\n  Address     : " + address +
                "\n  Telephone   : " + telephoneNo +
                "\n  NIC         : " + nicNumber +
                "\n  ────────────────────────────────────────";
    }
}