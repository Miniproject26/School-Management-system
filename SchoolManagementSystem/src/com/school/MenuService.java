package com.school;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuService {

    private Scanner scanner;

    public MenuService(Scanner scanner) { this.scanner = scanner; }

    public int readIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("  ⚠ Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    public String readNonEmptyString(String prompt) {
        String value = "";
        while (value.isEmpty()) {
            System.out.print(prompt);
            value = scanner.nextLine().trim();
            if (value.isEmpty())
                System.out.println("  ⚠ This field cannot be blank.");
        }
        return value;
    }

    public void showMainMenu() {
        System.out.println("\n╔══════════════════════════════════╗");
        System.out.println("║   OUSL SCHOOL MANAGEMENT SYSTEM  ║");
        System.out.println("╠══════════════════════════════════╣");
        System.out.println("║  1. Login                        ║");
        System.out.println("║  2. Exit                         ║");
        System.out.println("╚══════════════════════════════════╝");
    }

    public String[] showLoginPrompt() {
        System.out.println("\n--- LOGIN ---");
        scanner.nextLine();
        String userId   = readNonEmptyString("  Enter User ID   : ");
        String password = readNonEmptyString("  Enter Password  : ");
        return new String[]{userId, password};
    }

    public void handleChangePassword(User user) {
        System.out.println("\n  CHANGE PASSWORD");
        String current = readNonEmptyString("  Current Password     : ");
        if (!current.equals(user.getPassword())) {
            System.out.println("  ✗ Incorrect current password."); return;
        }
        String newPass = readNonEmptyString("  New Password         : ");
        String confirm = readNonEmptyString("  Confirm New Password : ");
        if (!newPass.equals(confirm)) {
            System.out.println("  ✗ Passwords do not match."); return;
        }
        if (newPass.length() < 4) {
            System.out.println("  ✗ Password must be at least 4 characters."); return;
        }
        user.setPassword(newPass);
        System.out.println("  ✓ Password changed successfully.");
    }

    // ================================================================
    // PRINCIPAL MENU
    // ================================================================

    public void showPrincipalMenu(Principal principal, AdminService adminService,
                                  ReportService reportService) {
        principal.showDashboard();
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  PRINCIPAL MENU");
            System.out.println("  ──────────────────────");
            System.out.println("  1. Manage Vice Principals");
            System.out.println("  2. Manage Sectional Heads");
            System.out.println("  3. Manage Users");
            System.out.println("  4. Manage Events");
            System.out.println("  5. Manage Guardians");
            System.out.println("  6. System Summary");
            System.out.println("  7. Full System Report");
            System.out.println("  8. Change Password");
            System.out.println("  0. Logout");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1: showVicePrincipalMenu(adminService);          break;
                case 2: showSectionalHeadMenu(adminService);          break;
                case 3: showUserManagementMenu(adminService);         break;
                case 4: showEventManagementMenu(principal.getName(),
                        adminService);                            break;
                case 5: showGuardianMenu(adminService);               break;
                case 6: System.out.println(adminService.getSystemSummary()); break;
                case 7: System.out.println(reportService.generateSystemReport()); break;
                case 8: handleChangePassword(principal);              break;
                case 0:
                    System.out.println("\n  Goodbye, " + principal.getName() + "!");
                    inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–8.");
            }
        }
    }

    private void showVicePrincipalMenu(AdminService adminService) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  VICE PRINCIPAL MANAGEMENT");
            System.out.println("  ──────────────────────");
            System.out.println("  1. Add Vice Principal");
            System.out.println("  2. Remove Vice Principal");
            System.out.println("  3. View All Vice Principals");
            System.out.println("  0. Back");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1: handleAddVicePrincipal(adminService); break;
                case 2: handleRemoveVicePrincipal(adminService); break;
                case 3: System.out.println(adminService.viewAllVicePrincipals()); break;
                case 0: inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–3.");
            }
        }
    }

    private void handleAddVicePrincipal(AdminService adminService) {
        System.out.println("\n  ADD VICE PRINCIPAL");
        String admNo  = readNonEmptyString("  Admission No       : ");
        String name   = readNonEmptyString("  Full Name          : ");
        String area   = readNonEmptyString("  Area/Responsibility: ");
        String nic    = readNonEmptyString("  NIC Number         : ");
        try {
            System.out.println("  ✓ " + adminService.addVicePrincipal(
                    admNo, name, area, nic));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleRemoveVicePrincipal(AdminService adminService) {
        System.out.println(adminService.viewAllVicePrincipals());
        String admNo   = readNonEmptyString("\n  Admission No to remove : ");
        String confirm = readNonEmptyString("  Are you sure? (yes/no) : ");
        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("  Cancelled."); return;
        }
        try {
            System.out.println("  ✓ " + adminService.removeVicePrincipal(admNo));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void showSectionalHeadMenu(AdminService adminService) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  SECTIONAL HEAD MANAGEMENT");
            System.out.println("  ──────────────────────");
            System.out.println("  1. Appoint Sectional Head");
            System.out.println("  2. Remove Sectional Head");
            System.out.println("  3. View Sectional Heads");
            System.out.println("  0. Back");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1: handleAppointSectionalHead(adminService); break;
                case 2: handleRemoveSectionalHead(adminService);  break;
                case 3: System.out.println(adminService.viewSectionalHeads()); break;
                case 0: inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–3.");
            }
        }
    }

    private void handleAppointSectionalHead(AdminService adminService) {
        System.out.println("\n  APPOINT SECTIONAL HEAD");
        System.out.println("  Sections: PRIMARY (Grades 1–5) | " +
                "MIDDLE (Grades 6–9) | UPPER (Grades 10–13)");
        String admNo   = readNonEmptyString("  Teacher Admission No : ");
        String section = readNonEmptyString("  Section              : ");
        try {
            System.out.println("  ✓ " + adminService.appointSectionalHead(admNo, section));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleRemoveSectionalHead(AdminService adminService) {
        System.out.println(adminService.viewSectionalHeads());
        String admNo = readNonEmptyString("\n  Teacher Admission No : ");
        try {
            System.out.println("  ✓ " + adminService.removeSectionalHead(admNo));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    // ================================================================
    // ADMIN MENU
    // ================================================================

    public void showAdminMenu(Admin admin, AdminService adminService,
                              ReportService reportService) {
        admin.showDashboard();
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  ADMIN MENU");
            System.out.println("  ──────────────────────");
            System.out.println("  1. Manage Users");
            System.out.println("  2. Manage Events");
            System.out.println("  3. Manage Guardians");
            System.out.println("  4. System Summary");
            System.out.println("  5. Full System Report");
            System.out.println("  6. Change Password");
            System.out.println("  0. Logout");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1: showUserManagementMenu(adminService);               break;
                case 2: showEventManagementMenu(admin.getName(), adminService); break;
                case 3: showGuardianMenu(adminService);                     break;
                case 4: System.out.println(adminService.getSystemSummary()); break;
                case 5: System.out.println(reportService.generateSystemReport()); break;
                case 6: handleChangePassword(admin);                        break;
                case 0:
                    System.out.println("\n  Goodbye, " + admin.getName() + "!");
                    inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–6.");
            }
        }
    }

    // ── VICE PRINCIPAL MENU ───────────────────────────────────────────

    public void showVicePrincipalMenu(VicePrincipal vp, AdminService adminService,
                                      ReportService reportService) {
        vp.showDashboard();
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  VICE PRINCIPAL MENU");
            System.out.println("  ──────────────────────");
            System.out.println("  1. View All Users");
            System.out.println("  2. View Sectional Heads");
            System.out.println("  3. System Summary");
            System.out.println("  4. Full System Report");
            System.out.println("  5. Change Password");
            System.out.println("  0. Logout");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1: System.out.println(adminService.viewAllUsers());     break;
                case 2: System.out.println(adminService.viewSectionalHeads()); break;
                case 3: System.out.println(adminService.getSystemSummary()); break;
                case 4: System.out.println(reportService.generateSystemReport()); break;
                case 5: handleChangePassword(vp);                            break;
                case 0:
                    System.out.println("\n  Goodbye, " + vp.getName() + "!");
                    inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–5.");
            }
        }
    }

    // ── SHARED USER / GUARDIAN / EVENT SUB-MENUS ─────────────────────

    private void showUserManagementMenu(AdminService adminService) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  USER MANAGEMENT");
            System.out.println("  ──────────────────────");
            System.out.println("  1. Add Teacher");
            System.out.println("  2. Add Student");
            System.out.println("  3. Search User");
            System.out.println("  4. Delete User");
            System.out.println("  5. View All Users");
            System.out.println("  6. Promote Student → Past Pupil");
            System.out.println("  7. Promote Teacher → Past Pupil");
            System.out.println("  0. Back");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1: handleAddTeacher(adminService);   break;
                case 2: handleAddStudent(adminService);   break;
                case 3: handleSearchUser(adminService);   break;
                case 4: handleDeleteUser(adminService);   break;
                case 5: System.out.println(adminService.viewAllUsers()); break;
                case 6: handlePromoteStudent(adminService); break;
                case 7: handlePromoteTeacher(adminService); break;
                case 0: inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–7.");
            }
        }
    }

    private void handleAddTeacher(AdminService adminService) {
        System.out.println("\n  ADD TEACHER");
        String admNo   = readNonEmptyString("  Admission No : ");
        String name    = readNonEmptyString("  Full Name    : ");
        String subject = readNonEmptyString("  Subject      : ");
        String nic     = readNonEmptyString("  NIC Number   : ");
        try {
            System.out.println("  ✓ " + adminService.addTeacher(admNo, name, subject, nic));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleAddStudent(AdminService adminService) {
        System.out.println("\n  ADD STUDENT");
        String admNo = readNonEmptyString("  Admission No       : ");
        String name  = readNonEmptyString("  Full Name          : ");
        int grade = 0;
        boolean validGrade = false;
        while (!validGrade) {
            String g = readNonEmptyString("  Grade (1–13)       : ");
            try { grade = Integer.parseInt(g); validGrade = true; }
            catch (NumberFormatException e) {
                System.out.println("  ⚠ Grade must be a number.");
            }
        }
        System.out.print("  NIC (Enter to skip): ");
        String nic = scanner.nextLine().trim();
        if (nic.isEmpty()) nic = null;
        try {
            System.out.println("  ✓ " + adminService.addStudent(admNo, name, grade, nic));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleSearchUser(AdminService adminService) {
        String id = readNonEmptyString("\n  Enter User ID : ");
        try { System.out.println(adminService.searchUser(id)); }
        catch (IllegalArgumentException e) { System.out.println("  ✗ " + e.getMessage()); }
    }

    private void handleDeleteUser(AdminService adminService) {
        String id      = readNonEmptyString("\n  Admission No to delete : ");
        String confirm = readNonEmptyString("  Are you sure? (yes/no) : ");
        if (!confirm.equalsIgnoreCase("yes")) {
            System.out.println("  Cancelled."); return;
        }
        try { System.out.println("  ✓ " + adminService.deleteUser(id)); }
        catch (IllegalArgumentException e) { System.out.println("  ✗ " + e.getMessage()); }
    }

    private void handlePromoteStudent(AdminService adminService) {
        System.out.println("\n  PROMOTE STUDENT → PAST PUPIL");
        String admNo = readNonEmptyString("  Student Admission No : ");
        int year = 0;
        boolean valid = false;
        while (!valid) {
            String y = readNonEmptyString("  Leaving Year        : ");
            try { year = Integer.parseInt(y); valid = true; }
            catch (NumberFormatException e) { System.out.println("  ⚠ Year must be a number."); }
        }
        try { System.out.println("  ✓ " + adminService.promoteStudentToPastPupil(admNo, year)); }
        catch (IllegalArgumentException e) { System.out.println("  ✗ " + e.getMessage()); }
    }

    private void handlePromoteTeacher(AdminService adminService) {
        System.out.println("\n  PROMOTE TEACHER → PAST PUPIL");
        String admNo = readNonEmptyString("  Teacher Admission No : ");
        int year = 0;
        boolean valid = false;
        while (!valid) {
            String y = readNonEmptyString("  Leaving Year        : ");
            try { year = Integer.parseInt(y); valid = true; }
            catch (NumberFormatException e) { System.out.println("  ⚠ Year must be a number."); }
        }
        try { System.out.println("  ✓ " + adminService.promoteTeacherToPastPupil(admNo, year)); }
        catch (IllegalArgumentException e) { System.out.println("  ✗ " + e.getMessage()); }
    }

    private void showGuardianMenu(AdminService adminService) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  GUARDIAN MANAGEMENT");
            System.out.println("  ──────────────────────");
            System.out.println("  1. Add Guardian");
            System.out.println("  2. View Guardians for Student");
            System.out.println("  3. View All Guardians");
            System.out.println("  0. Back");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1: handleAddGuardian(adminService);             break;
                case 2: handleViewGuardiansForStudent(adminService); break;
                case 3: System.out.println(adminService.viewAllGuardians()); break;
                case 0: inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–3.");
            }
        }
    }

    private void handleAddGuardian(AdminService adminService) {
        System.out.println("\n  ADD GUARDIAN");
        String studentId = readNonEmptyString("  Student Admission No : ");
        String name      = readNonEmptyString("  Guardian Name        : ");
        String role      = readNonEmptyString("  Role (Father/Mother) : ");
        String career    = readNonEmptyString("  Career               : ");
        String address   = readNonEmptyString("  Address              : ");
        String phone     = readNonEmptyString("  Telephone (10 digits): ");
        String nic       = readNonEmptyString("  Guardian NIC         : ");
        try {
            System.out.println("  ✓ " + adminService.addGuardian(
                    studentId, name, career, address, role, phone, nic));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleViewGuardiansForStudent(AdminService adminService) {
        String id = readNonEmptyString("  Student Admission No : ");
        try { System.out.println(adminService.viewGuardiansForStudent(id)); }
        catch (IllegalArgumentException e) { System.out.println("  ✗ " + e.getMessage()); }
    }

    private void showEventManagementMenu(String organizerName,
                                         AdminService adminService) {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  EVENT MANAGEMENT");
            System.out.println("  ──────────────────────");
            System.out.println("  1. Add Event");
            System.out.println("  2. View All Events");
            System.out.println("  3. Delete Event");
            System.out.println("  0. Back");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1: handleAddEvent(organizerName, adminService); break;
                case 2: System.out.println(adminService.viewAllEvents()); break;
                case 3: handleDeleteEvent(adminService); break;
                case 0: inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–3.");
            }
        }
    }

    private void handleAddEvent(String organizerName, AdminService adminService) {
        System.out.println("\n  ADD EVENT");
        String title = readNonEmptyString("  Event Title        : ");
        String date  = readNonEmptyString("  Date (YYYY-MM-DD)  : ");
        String desc  = readNonEmptyString("  Description        : ");
        try {
            System.out.println("  ✓ " + adminService.addEvent(
                    title, date, desc, organizerName));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleDeleteEvent(AdminService adminService) {
        System.out.println(adminService.viewAllEvents());
        String id = readNonEmptyString("\n  Event ID to delete : ");
        try { System.out.println("  ✓ " + adminService.deleteEvent(id)); }
        catch (IllegalArgumentException e) { System.out.println("  ✗ " + e.getMessage()); }
    }

    // ================================================================
    // TEACHER MENU
    // ================================================================

    public void showTeacherMenu(Teacher teacher, TeacherService teacherService,
                                ReportService reportService) {
        teacher.showDashboard();
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  TEACHER MENU");
            if (teacher.isSectionalHead())
                System.out.println("  [ " + teacher.getSection() + " SECTION HEAD ]");
            System.out.println("  ──────────────────────");
            System.out.println("  1.  Mark Arrival");
            System.out.println("  2.  Mark Departure");
            System.out.println("  3.  Mark Absent");
            System.out.println("  4.  View All Attendance");
            System.out.println("  5.  Enter Student Mark");
            System.out.println("  6.  View All Marks");
            System.out.println("  7.  Post Assignment");
            System.out.println("  8.  View Assignments & Submissions");
            System.out.println("  9.  Class Performance Report");
            System.out.println("  10. Change Password");
            System.out.println("  0.  Logout");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1:  handleMarkArrival(teacher, teacherService);   break;
                case 2:  handleMarkDeparture(teacher, teacherService); break;
                case 3:  handleMarkAbsent(teacher, teacherService);    break;
                case 4:  System.out.println(teacherService.viewAllAttendance()); break;
                case 5:  handleEnterMark(teacher, teacherService);     break;
                case 6:  System.out.println(teacherService.viewAllMarks()); break;
                case 7:  handlePostAssignment(teacher, teacherService); break;
                case 8:  handleViewSubmissions(teacherService);        break;
                case 9:  System.out.println(reportService.generateClassReport(
                        teacher.getSubject(), teacher.getName())); break;
                case 10: handleChangePassword(teacher);                break;
                case 0:
                    System.out.println("\n  Goodbye, " + teacher.getName() + "!");
                    inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–10.");
            }
        }
    }

    private void handleMarkArrival(Teacher teacher, TeacherService teacherService) {
        System.out.println("\n  MARK ARRIVAL");
        System.out.println(teacherService.listStudents());
        String studentId   = readNonEmptyString("\n  Student Admission No : ");
        String date        = readNonEmptyString("  Date (YYYY-MM-DD)    : ");
        String arrivalTime = readNonEmptyString("  Arrival Time (HH:mm) : ");
        try {
            System.out.println("  ✓ " + teacherService.markArrival(
                    studentId, date, arrivalTime, teacher.getName()));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleMarkDeparture(Teacher teacher, TeacherService teacherService) {
        System.out.println("\n  MARK DEPARTURE");
        String studentId     = readNonEmptyString("  Student Admission No   : ");
        String date          = readNonEmptyString("  Date (YYYY-MM-DD)      : ");
        String departureTime = readNonEmptyString("  Departure Time (HH:mm) : ");
        try {
            System.out.println("  ✓ " + teacherService.markDeparture(
                    studentId, date, departureTime, teacher.getName()));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleMarkAbsent(Teacher teacher, TeacherService teacherService) {
        System.out.println("\n  MARK ABSENT");
        System.out.println(teacherService.listStudents());
        String studentId = readNonEmptyString("\n  Student Admission No : ");
        String date      = readNonEmptyString("  Date (YYYY-MM-DD)    : ");
        try {
            System.out.println("  ✓ " + teacherService.markAbsent(
                    studentId, date, teacher.getName()));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleEnterMark(Teacher teacher, TeacherService teacherService) {
        System.out.println("\n  ENTER STUDENT MARK");
        System.out.println(teacherService.listStudents());
        String studentId = readNonEmptyString("\n  Student Admission No : ");
        String subject   = readNonEmptyString("  Subject              : ");
        double mark = 0;
        boolean valid = false;
        while (!valid) {
            String m = readNonEmptyString("  Mark (0–100)         : ");
            try { mark = Double.parseDouble(m); valid = true; }
            catch (NumberFormatException e) {
                System.out.println("  ⚠ Mark must be a number (e.g. 85.5)."); }
        }
        try {
            System.out.println("  ✓ " + teacherService.enterMark(
                    studentId, subject, mark, teacher.getName()));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handlePostAssignment(Teacher teacher, TeacherService teacherService) {
        System.out.println("\n  POST ASSIGNMENT");
        String title   = readNonEmptyString("  Title                : ");
        String desc    = readNonEmptyString("  Description          : ");
        String dueDate = readNonEmptyString("  Due Date (YYYY-MM-DD): ");
        try {
            System.out.println("  ✓ " + teacherService.postAssignment(
                    title, desc, dueDate, teacher.getName(), teacher.getSubject()));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    private void handleViewSubmissions(TeacherService teacherService) {
        System.out.println(teacherService.viewAllAssignments());
        if (teacherService.getAssignments().isEmpty()) return;
        String id = readNonEmptyString("\n  Assignment ID : ");
        try { System.out.println(teacherService.viewSubmissions(id)); }
        catch (IllegalArgumentException e) { System.out.println("  ✗ " + e.getMessage()); }
    }

    // ================================================================
    // STUDENT MENU
    // ================================================================

    public void showStudentMenu(Student student, StudentService studentService,
                                ReportService reportService) {
        student.showDashboard();
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  STUDENT MENU");
            System.out.println("  ──────────────────────");
            System.out.println("  1. View My Attendance");
            System.out.println("  2. View My Marks");
            System.out.println("  3. Submit Assignment");
            System.out.println("  4. My Full Report Card");
            System.out.println("  5. Change Password");
            System.out.println("  0. Logout");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1: System.out.println(
                        studentService.viewMyAttendance(student.getUserId())); break;
                case 2: System.out.println(
                        studentService.viewMyMarks(student.getUserId())); break;
                case 3: handleSubmitAssignment(student, studentService); break;
                case 4: System.out.println(reportService.generateStudentReportCard(
                        student.getUserId(), student.getName(), student.getGrade())); break;
                case 5: handleChangePassword(student); break;
                case 0:
                    System.out.println("\n  Goodbye, " + student.getName() + "!");
                    inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–5.");
            }
        }
    }

    private void handleSubmitAssignment(Student student,
                                        StudentService studentService) {
        System.out.println("\n  SUBMIT ASSIGNMENT");
        System.out.println(studentService.viewAvailableAssignments(student.getUserId()));
        String assignmentId = readNonEmptyString("\n  Assignment ID              : ");
        String filePath     = readNonEmptyString(
                "  File Path\n  (e.g. C:/Users/Name/file.pdf)\n  → ");
        String date         = readNonEmptyString("  Submission Date (YYYY-MM-DD): ");
        try {
            System.out.println("  ✓ " + studentService.submitAssignment(
                    student.getUserId(), student.getName(),
                    assignmentId, filePath, date));
        } catch (IllegalArgumentException e) {
            System.out.println("  ✗ " + e.getMessage());
        }
    }

    // ================================================================
    // PAST PUPIL MENU
    // ================================================================

    public void showPastPupilMenu(PastPupil pastPupil, ReportService reportService) {
        pastPupil.showDashboard();
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n  PAST PUPIL MENU");
            System.out.println("  ──────────────────────");
            System.out.println("  1. View My Records");
            System.out.println("  2. Change Password");
            System.out.println("  0. Logout");

            int choice = readIntInput("  Select option: ");
            switch (choice) {
                case 1:
                    System.out.println(
                            "\n  Previous Role : " + pastPupil.getPreviousRole() +
                                    "\n  Admission No  : " + pastPupil.getAdmissionNumber() +
                                    "\n  Leaving Year  : " + pastPupil.getGraduationYear() +
                                    "\n  NIC           : " + (pastPupil.getNicNumber() != null
                                    ? pastPupil.getNicNumber() : "N/A"));
                    break;
                case 2: handleChangePassword(pastPupil); break;
                case 0:
                    System.out.println("\n  Goodbye, " + pastPupil.getName() + "!");
                    inMenu = false; break;
                default: System.out.println("  ⚠ Choose 0–2.");
            }
        }
    }
}