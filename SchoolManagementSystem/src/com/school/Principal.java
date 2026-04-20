package com.school;

// Only ONE Principal exists in the system.
// Principal has the highest authority — can do everything Admin can,
// plus appoint/remove Vice Principals and Sectional Heads.
public class Principal extends User {

    // Fixed userId for Principal
    public Principal(String password) {
        super("principal", "Principal", password, "PRINCIPAL", "N/A");
    }

    @Override
    public void showDashboard() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║       PRINCIPAL DASHBOARD        ║");
        System.out.println("║  Welcome, " + name+"             ║");
        System.out.println("╚══════════════════════════════════╝");
    }
}
