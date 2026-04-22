package com.school;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;

public class AdminService {

    private Principal                principal;
    private Admin                    singleAdmin;
    private ArrayList<VicePrincipal> vicePrincipals;
    private ArrayList<Teacher>       teachers;
    private ArrayList<Student>       students;
    private ArrayList<PastPupil>     pastPupils;
    private ArrayList<Event>         events;
    private ArrayList<Guardian>      guardians;

    // Section name constants
    public static final String PRIMARY = "PRIMARY";   // Grades 1–5
    public static final String MIDDLE  = "MIDDLE";    // Grades 6–9
    public static final String UPPER   = "UPPER";     // Grades 10–13

    public AdminService(Principal                principal,
                        Admin                    singleAdmin,
                        ArrayList<VicePrincipal> vicePrincipals,
                        ArrayList<Teacher>       teachers,
                        ArrayList<Student>       students,
                        ArrayList<PastPupil>     pastPupils,
                        ArrayList<Event>         events,
                        ArrayList<Guardian>      guardians) {
        this.principal      = principal;
        this.singleAdmin    = singleAdmin;
        this.vicePrincipals = vicePrincipals;
        this.teachers       = teachers;
        this.students       = students;
        this.pastPupils     = pastPupils;
        this.events         = events;
        this.guardians      = guardians;
    }

    // ================================================================
    // SECTION 1 — VICE PRINCIPAL MANAGEMENT (Principal only)
    // ================================================================

    public String addVicePrincipal(String admissionNo, String name,
                                   String responsibility, String nicNumber) {
        if (vicePrincipals.size() >= 4)
            throw new IllegalArgumentException(
                    "Maximum of 4 Vice Principals allowed. " +
                            "Remove one before adding another.");

        if (findUserById(admissionNo) != null)
            throw new IllegalArgumentException(
                    "ID '" + admissionNo + "' already exists.");

        if (nicNumber == null || nicNumber.isBlank())
            throw new IllegalArgumentException("Vice Principal NIC cannot be blank.");

        vicePrincipals.add(new VicePrincipal(
                admissionNo, name, nicNumber, responsibility, nicNumber));

        return "Vice Principal '" + name + "' added. " +
                "Default password is their NIC. " +
                "(" + vicePrincipals.size() + "/4 slots used)";
    }

    public String removeVicePrincipal(String admissionNo) {
        for (int i = 0; i < vicePrincipals.size(); i++) {
            if (vicePrincipals.get(i).getUserId().equals(admissionNo)) {
                String name = vicePrincipals.get(i).getName();
                vicePrincipals.remove(i);
                return "Vice Principal '" + name + "' removed.";
            }
        }
        throw new IllegalArgumentException(
                "No Vice Principal found with ID '" + admissionNo + "'.");
    }

    public String viewAllVicePrincipals() {
        if (vicePrincipals.isEmpty())
            return "  No Vice Principals appointed yet.";

        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ VICE PRINCIPALS (")
                .append(vicePrincipals.size()).append("/4) ══════════════\n");
        for (VicePrincipal vp : vicePrincipals) {
            sb.append("  ID: ").append(vp.getUserId())
                    .append(" | Name: ").append(vp.getName())
                    .append(" | Area: ").append(vp.getResponsibility())
                    .append("\n");
        }
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    // ================================================================
    // SECTION 2 — SECTIONAL HEAD MANAGEMENT (Principal only)
    // ================================================================

    // Appoints an existing teacher as head of a section.
    // Each section can only have ONE head at a time.
    public String appointSectionalHead(String teacherAdmNo, String section) {
        section = section.toUpperCase();
        if (!section.equals(PRIMARY) && !section.equals(MIDDLE) &&
                !section.equals(UPPER))
            throw new IllegalArgumentException(
                    "Invalid section. Use: PRIMARY, MIDDLE, or UPPER.");

        Teacher teacher = findTeacherById(teacherAdmNo);
        if (teacher == null)
            throw new IllegalArgumentException(
                    "No teacher found with admission number '" + teacherAdmNo + "'.");

        // Check if section already has a head — remove first if so
        for (Teacher t : teachers) {
            if (t.isSectionalHead() && section.equals(t.getSection())) {
                t.removeFromSectionalHead();
                break;
            }
        }

        teacher.appointAsSectionalHead(section);
        return "Teacher '" + teacher.getName() + "' appointed as " +
                section + " Section Head.";
    }

    public String removeSectionalHead(String teacherAdmNo) {
        Teacher teacher = findTeacherById(teacherAdmNo);
        if (teacher == null)
            throw new IllegalArgumentException(
                    "No teacher found with ID '" + teacherAdmNo + "'.");
        if (!teacher.isSectionalHead())
            throw new IllegalArgumentException(
                    teacher.getName() + " is not currently a sectional head.");

        String section = teacher.getSection();
        teacher.removeFromSectionalHead();
        return "'" + teacher.getName() + "' removed as " + section + " Section Head.";
    }

    public String viewSectionalHeads() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ SECTIONAL HEADS ═══════════════════\n");

        String[] sections = {PRIMARY, MIDDLE, UPPER};
        for (String section : sections) {
            sb.append("  ").append(section).append(" SECTION  : ");
            boolean found = false;
            for (Teacher t : teachers) {
                if (t.isSectionalHead() && section.equals(t.getSection())) {
                    sb.append(t.getName())
                            .append(" (").append(t.getUserId()).append(")");
                    found = true;
                    break;
                }
            }
            if (!found) sb.append("Not appointed");
            sb.append("\n");
        }
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    // ================================================================
    // SECTION 3 — USER MANAGEMENT
    // ================================================================

    public String addTeacher(String admissionNo, String name,
                             String subject, String nicNumber) {
        if (findUserById(admissionNo) != null)
            throw new IllegalArgumentException(
                    "Admission No '" + admissionNo + "' already exists.");
        if (nicNumber == null || nicNumber.isBlank())
            throw new IllegalArgumentException("Teacher NIC cannot be blank.");

        teachers.add(new Teacher(admissionNo, name, nicNumber, subject, nicNumber));
        return "Teacher '" + name + "' added. Default password is their NIC.";
    }

    public String addStudent(String admissionNo, String name,
                             int grade, String nicNumber) {
        if (findUserById(admissionNo) != null)
            throw new IllegalArgumentException(
                    "Admission No '" + admissionNo + "' already exists.");
        if (grade < 1 || grade > 13)
            throw new IllegalArgumentException("Grade must be between 1 and 13.");

        String password;
        String nic;

        if (nicNumber == null || nicNumber.isBlank() ||
                nicNumber.equalsIgnoreCase("N/A")) {
            password = admissionNo;
            nic      = null;
        } else {
            password = nicNumber;
            nic      = nicNumber;
        }

        students.add(new Student(admissionNo, name, password, grade, nic));
        return "Student '" + name + "' added. " +
                (nic != null ? "Default password is their NIC."
                        : "⚠ No NIC. Add guardian to set default password.");
    }

    public String addGuardian(String studentId, String name, String career,
                              String address, String role,
                              String telephoneNo, String nicNumber) {
        Student student = findStudentById(studentId);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with admission number '" + studentId + "'.");
        if (nicNumber == null || nicNumber.isBlank())
            throw new IllegalArgumentException("Guardian NIC cannot be blank.");
        if (!telephoneNo.matches("\\d{10}"))
            throw new IllegalArgumentException(
                    "Telephone must be 10 digits. You entered: '" + telephoneNo + "'");

        String guardianId = String.format("G%03d", guardians.size() + 1);
        guardians.add(new Guardian(guardianId, studentId, name, career,
                address, role, telephoneNo, nicNumber));

        String msg = "Guardian '" + name + "' added for '" + student.getName() + "'.";
        if (!student.hasNic()) {
            student.setPassword(nicNumber);
            msg += " Student password updated to guardian's NIC.";
        }
        return msg;
    }

    public String viewGuardiansForStudent(String studentId) {
        Student student = findStudentById(studentId);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with admission number '" + studentId + "'.");

        StringBuilder sb = new StringBuilder();
        sb.append("\n  Guardians for: ").append(student.getName()).append("\n");
        boolean found = false;
        for (Guardian g : guardians) {
            if (g.getStudentId().equals(studentId)) {
                sb.append(g);
                found = true;
            }
        }
        if (!found) sb.append("  No guardians recorded for this student.");
        return sb.toString();
    }

    public String viewAllGuardians() {
        if (guardians.isEmpty()) return "  No guardian records yet.";
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ ALL GUARDIAN RECORDS ══════════════\n");
        for (Guardian g : guardians) sb.append(g).append("\n");
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    public String promoteStudentToPastPupil(String admissionNo, int leavingYear) {
        Student student = findStudentById(admissionNo);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with admission number '" + admissionNo + "'.");

        pastPupils.add(new PastPupil(
                student.getAdmissionNumber(), student.getName(),
                student.getPassword(), leavingYear,
                student.getNicNumber(), "STUDENT"));

        students.removeIf(s -> s.getUserId().equals(admissionNo));
        return "Student '" + student.getName() +
                "' moved to Past Pupils (Year: " + leavingYear + ").";
    }

    public String promoteTeacherToPastPupil(String admissionNo, int leavingYear) {
        Teacher teacher = findTeacherById(admissionNo);
        if (teacher == null)
            throw new IllegalArgumentException(
                    "No teacher found with admission number '" + admissionNo + "'.");

        pastPupils.add(new PastPupil(
                teacher.getAdmissionNumber(), teacher.getName(),
                teacher.getPassword(), leavingYear,
                teacher.getNicNumber(), "TEACHER"));

        teachers.removeIf(t -> t.getUserId().equals(admissionNo));
        return "Teacher '" + teacher.getName() +
                "' moved to Past Pupils (Year: " + leavingYear + ").";
    }

    public String deleteUser(String userId) {
        for (int i = 0; i < teachers.size(); i++) {
            if (teachers.get(i).getUserId().equals(userId)) {
                String name = teachers.get(i).getName();
                teachers.remove(i);
                return "Teacher '" + name + "' deleted.";
            }
        }
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getUserId().equals(userId)) {
                String name = students.get(i).getName();
                students.remove(i);
                return "Student '" + name + "' deleted.";
            }
        }
        for (int i = 0; i < pastPupils.size(); i++) {
            if (pastPupils.get(i).getUserId().equals(userId)) {
                String name = pastPupils.get(i).getName();
                pastPupils.remove(i);
                return "Past Pupil '" + name + "' deleted.";
            }
        }
        throw new IllegalArgumentException("No user found with ID '" + userId + "'.");
    }

    public String searchUser(String userId) {
        User found = findUserById(userId);
        if (found == null)
            throw new IllegalArgumentException(
                    "No user found with ID '" + userId + "'.");

        StringBuilder sb = new StringBuilder();
        sb.append("\n  ── User Found ──────────────────\n");
        sb.append("  ID   : ").append(found.getUserId()).append("\n");
        sb.append("  Name : ").append(found.getName()).append("\n");
        sb.append("  Role : ").append(found.getRole()).append("\n");
        sb.append("  NIC  : ").append(
                found.getNicNumber() != null ? found.getNicNumber() : "N/A").append("\n");

        if (found instanceof VicePrincipal)
            sb.append("  Area : ").append(
                    ((VicePrincipal) found).getResponsibility());
        else if (found instanceof Teacher) {
            Teacher t = (Teacher) found;
            sb.append("  Subject : ").append(t.getSubject());
            if (t.isSectionalHead())
                sb.append("\n  Head of : ").append(t.getSection()).append(" SECTION");
        } else if (found instanceof Student)
            sb.append("  Grade : ").append(((Student) found).getGrade());
        else if (found instanceof PastPupil)
            sb.append("  Grad Year : ").append(
                    ((PastPupil) found).getGraduationYear());

        sb.append("\n  ────────────────────────────────");
        return sb.toString();
    }

    public String viewAllUsers() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ ALL USERS IN SYSTEM ═══════════════\n");

        sb.append("\n  PRINCIPAL\n");
        sb.append("  ").append(principal).append("\n");

        sb.append("\n  ADMIN\n");
        sb.append("  ").append(singleAdmin).append("\n");

        sb.append("\n  VICE PRINCIPALS (").append(vicePrincipals.size()).append("/4)\n");
        if (vicePrincipals.isEmpty()) sb.append("  (none)\n");
        else for (VicePrincipal vp : vicePrincipals)
            sb.append("  ").append(vp).append("\n");

        sb.append("\n  TEACHERS (").append(teachers.size()).append(")\n");
        if (teachers.isEmpty()) sb.append("  (none)\n");
        else for (Teacher t : teachers)
            sb.append("  ").append(t).append("\n");

        sb.append("\n  STUDENTS (").append(students.size()).append(")\n");
        if (students.isEmpty()) sb.append("  (none)\n");
        else for (Student s : students)
            sb.append("  ").append(s).append("\n");

        sb.append("\n  PAST PUPILS (").append(pastPupils.size()).append(")\n");
        if (pastPupils.isEmpty()) sb.append("  (none)\n");
        else for (PastPupil p : pastPupils)
            sb.append("  ").append(p).append("\n");

        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    // ================================================================
    // SECTION 4 — EVENT MANAGEMENT
    // ================================================================

    private String generateEventId() {
        return String.format("E%03d", events.size() + 1);
    }

    public String addEvent(String title, String date,
                           String description, String organizer) {
        if (title.isBlank())
            throw new IllegalArgumentException("Event title cannot be blank.");
        validateDate(date);
        String id = generateEventId();
        events.add(new Event(id, title, date, description, organizer));
        return "Event '" + title + "' added with ID: " + id;
    }

    public String viewAllEvents() {
        if (events.isEmpty()) return "  No events scheduled yet.";
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ SCHEDULED EVENTS ══════════════════\n");
        for (Event e : events) {
            sb.append(e).append("\n");
            sb.append("    Description: ").append(e.getDescription()).append("\n");
        }
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    public String deleteEvent(String eventId) {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getEventId().equalsIgnoreCase(eventId)) {
                String title = events.get(i).getTitle();
                events.remove(i);
                return "Event '" + title + "' deleted.";
            }
        }
        throw new IllegalArgumentException(
                "No event found with ID '" + eventId + "'.");
    }

    // ================================================================
    // SECTION 5 — SYSTEM SUMMARY
    // ================================================================

    public String getSystemSummary() {
        int total = 1 + 1 + vicePrincipals.size() + teachers.size() +
                students.size() + pastPupils.size();
        return "\n  ══ SYSTEM SUMMARY ════════════════════" +
                "\n  Principal     : 1" +
                "\n  Admin         : 1" +
                "\n  Vice Principals: " + vicePrincipals.size() + "/4" +
                "\n  Teachers      : " + teachers.size() +
                "\n  Students      : " + students.size() +
                "\n  Past Pupils   : " + pastPupils.size() +
                "\n  Guardians     : " + guardians.size() +
                "\n  ─────────────────────────────────────" +
                "\n  Total Users   : " + total +
                "\n  Events        : " + events.size() +
                "\n  ══════════════════════════════════════";
    }

    // ================================================================
    // PUBLIC + PRIVATE HELPERS
    // ================================================================

    public User findUserById(String userId) {
        if (principal.getUserId().equals(userId))   return principal;
        if (singleAdmin.getUserId().equals(userId)) return singleAdmin;
        for (VicePrincipal vp : vicePrincipals)
            if (vp.getUserId().equals(userId)) return vp;
        for (Teacher t   : teachers)
            if (t.getUserId().equals(userId)) return t;
        for (Student s   : students)
            if (s.getUserId().equals(userId)) return s;
        for (PastPupil p : pastPupils)
            if (p.getUserId().equals(userId)) return p;
        return null;
    }

    private Student findStudentById(String id) {
        for (Student s : students)
            if (s.getUserId().equals(id)) return s;
        return null;
    }

    private Teacher findTeacherById(String id) {
        for (Teacher t : teachers)
            if (t.getUserId().equals(id)) return t;
        return null;
    }

    private void validateDate(String date) {
        try {
            DateTimeFormatter fmt = DateTimeFormatter
                    .ofPattern("uuuu-MM-dd")
                    .withResolverStyle(ResolverStyle.STRICT);
            LocalDate.parse(date, fmt);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Invalid date: '" + date + "'. Use YYYY-MM-DD.");
        }
    }
}