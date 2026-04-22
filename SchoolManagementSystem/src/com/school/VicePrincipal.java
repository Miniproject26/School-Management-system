package com.school;

// 2–4 Vice Principals allowed.
// Each has a designated area of responsibility.
public class VicePrincipal extends User {

    private String admissionNumber;
    private String responsibility; // e.g. "Academic Affairs", "Discipline"

    public VicePrincipal(String admissionNumber, String name,
                         String password, String responsibility,
                         String nicNumber) {
        super(admissionNumber, name, password, "VICE_PRINCIPAL", nicNumber);
        this.admissionNumber = admissionNumber;
        this.responsibility  = responsibility;
    }

    public String getAdmissionNumber() { return admissionNumber; }
    public String getResponsibility()  { return responsibility; }

    @Override
    public void showDashboard() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║    VICE PRINCIPAL DASHBOARD      ║");
        System.out.println("║  Welcome, " + name);
        System.out.println("║  Area : " + responsibility);
        System.out.println("╚══════════════════════════════════╝");
    }
}