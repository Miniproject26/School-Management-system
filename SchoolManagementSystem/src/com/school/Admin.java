package com.school;

// Admin is now a supporting staff role under the Principal.
// There is still only one Admin account (userId = "admin").
public class Admin extends User {

    private String department;

    public Admin(String password, String department) {
        super("admin", "System Administrator", password, "ADMIN", "N/A");
        this.department = department;
    }

    public String getDepartment() { return department; }

    @Override
    public void showDashboard() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║        ADMIN DASHBOARD           ║");
        System.out.println("║  Welcome, " + name +"            ║");
        System.out.println("║  Department: " + department+ "   ║");
        System.out.println("╚══════════════════════════════════╝");
    }
}