package com.uni;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // ── Authority roles ───────────────────────────────────────────────
    static Principal                 principal;
    static Admin                     singleAdmin;
    static ArrayList<VicePrincipal>  vicePrincipals = new ArrayList<>();

    // ── Staff & Students ──────────────────────────────────────────────
    static ArrayList<Teacher>        teachers       = new ArrayList<>();
    static ArrayList<Student>        students       = new ArrayList<>();
    static ArrayList<Pastpupil>      pastPupils     = new ArrayList<>();

    // ── Supporting data ───────────────────────────────────────────────
    static ArrayList<Event>            events            = new ArrayList<>();
    static ArrayList<Guardian>         guardians         = new ArrayList<>();
    static ArrayList<AttendanceRec> attendanceRecords = new ArrayList<>();
    static ArrayList<MarkRec>       markRecords       = new ArrayList<>();
    static ArrayList<Assignment>       assignments       = new ArrayList<>();

    public static void main(String[] args) {

        seedData();

        Scanner scanner = new Scanner(System.in);

        AuthService    authService    = new AuthService(
                principal, singleAdmin, vicePrincipals,
                teachers, students, pastPupils);

        AdminService   adminService   = new AdminService(
                principal, singleAdmin, vicePrincipals,
                teachers, students, pastPupils, events, guardians);

        TeacherService teacherService = new TeacherService(
                students, attendanceRecords, markRecords, assignments);

        StudentService studentService = new StudentService(
                attendanceRecords, markRecords, assignments);

        ReportService  reportService  = new ReportService(
                students, teachers, vicePrincipals, pastPupils,
                attendanceRecords, markRecords, assignments, events);

        MenuService    menuService    = new MenuService(scanner);

        int total = 2 + vicePrincipals.size() + teachers.size() +
                students.size() + pastPupils.size();
        System.out.println("  System initialised. " + total + " users loaded.");

        boolean running = true;
        while (running) {
            menuService.showMainMenu();
            int choice = menuService.readIntInput("  Select option: ");
            switch (choice) {
                case 1:
                    handleLogin(authService, menuService, adminService,
                            teacherService, studentService, reportService);
                    break;
                case 2:
                    System.out.println("\n  Thank you for using SMS. Goodbye!\n");
                    running = false;
                    break;
                default:
                    System.out.println("  ⚠ Invalid option. Enter 1 or 2.");
            }
        }
        scanner.close();
    }

    private static void handleLogin(AuthService    authService,
                                    MenuService    menuService,
                                    AdminService   adminService,
                                    TeacherService teacherService,
                                    StudentService studentService,
                                    ReportService  reportService) {
        String[] creds = menuService.showLoginPrompt();
        User loggedInUser = authService.login(creds[0], creds[1]);

        if (loggedInUser == null) {
            System.out.println("\n  ✗ Login failed. Incorrect ID or Password.");
            return;
        }

        System.out.println("\n  ✓ Welcome, " + loggedInUser.getName() + "!");

        if (loggedInUser instanceof Principal) {
            menuService.showPrincipalMenu(
                    (Principal) loggedInUser, adminService, reportService);

        } else if (loggedInUser instanceof Admin) {
            menuService.showAdminMenu(
                    (Admin) loggedInUser, adminService, reportService);

        } else if (loggedInUser instanceof VicePrincipal) {
            menuService.showVicePrincipalMenu(
                    (VicePrincipal) loggedInUser, adminService, reportService);

        } else if (loggedInUser instanceof Teacher) {
            menuService.showTeacherMenu(
                    (Teacher) loggedInUser, teacherService, reportService);

        } else if (loggedInUser instanceof Student) {
            menuService.showStudentMenu(
                    (Student) loggedInUser, studentService, reportService);

        } else if (loggedInUser instanceof Pastpupil) {
            menuService.showPastPupilMenu(
                    (Pastpupil) loggedInUser, reportService);
        }
    }

    private static void seedData() {

        // ── Principal — ID: principal, default password: principal123
        principal  = new Principal("principal123");

        // ── Admin — ID: admin, default password: admin123
        singleAdmin = new Admin("admin123", "Administration");

        // ── Vice Principals (2 seeded, max 4)
        vicePrincipals.add(new VicePrincipal(
                "VP001", "Mrs. Kumari Dias",
                "198801234567", "Academic Affairs", "198801234567"));
        vicePrincipals.add(new VicePrincipal(
                "VP002", "Mr. Nimal Jayasuriya",
                "197512345678", "Student Welfare",  "197512345678"));

        // ── Teachers
        teachers.add(new Teacher("TCH001", "Mr. Fernando",
                "199012345678", "Mathematics", "199012345678"));
        teachers.add(new Teacher("TCH002", "Ms. Jayasinghe",
                "198556781234", "Science",     "198556781234"));
        teachers.add(new Teacher("TCH003", "Mr. Bandara",
                "197834561234", "English",     "197834561234"));
        teachers.add(new Teacher("TCH004", "Mrs. Perera",
                "198234561234", "History",     "198234561234"));

        // Appoint sectional heads from existing teachers
        teachers.get(0).appointedSectionalHead("PRIMARY");  // Mr. Fernando
        teachers.get(1).appointedSectionalHead("MIDDLE");   // Ms. Jayasinghe
        teachers.get(2).appointedSectionalHead("UPPER");    // Mr. Bandara

        // ── Students
        students.add(new Student("STU001", "Kamal Kumara",
                "200112345678", 11, "200112345678"));
        students.add(new Student("STU002", "Nimal Perera",
                "STU002", 7, null));             // No NIC — guardian sets password
        students.add(new Student("STU003", "Sanduni Silva",
                "200356781234", 12, "200356781234"));

        // ── Guardian for STU002
        // FIX: Added L suffix to NIC literal — 197212345678 exceeds Integer.MAX_VALUE
        guardians.add(new Guardian("G001", "STU002",
                "Sunil Perera", "Engineer",
                "123 Galle Road, Colombo", "Father",
                0771234567, 197212345678L));

        // Update STU002 password to guardian NIC
        for (Student s : students)
            if (s.getUsername().equals("STU002"))
                s.passwordSet("197212345678");

        // ── Past Pupils
        pastPupils.add(new Pastpupil("PP001", "Rohan Wijeratne",
                "199956781234", 2022, "199956781234", "STUDENT"));
        pastPupils.add(new Pastpupil("TCH099", "Mrs. Kumari Silva",
                "196834561234", 2023, "196834561234", "TEACHER"));
    }
}
