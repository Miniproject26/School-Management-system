package com.uni;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;


public class AdminService {
    private Principal principal;
    private Admin Admin;
    private ArrayList<VicePrincipal> vicePrincipals;
    private ArrayList< Teacher> teachers;
    private ArrayList<Student> students;
    private ArrayList<Event> events;
    private ArrayList<Guardian> guardians;
    private ArrayList<Pastpupil> pastpupils;

    public static final String PRIMARY = "PRIMARY";
    public static final String MIDDLE  = "MIDDLE";
    public static final String UPPER   = "UPPER";

    public AdminService(Principal principal,
                        Admin Admin,
                        ArrayList<VicePrincipal>  vicePrincipals,
                        ArrayList<Teacher>  teachers,
                        ArrayList<Student>  students,
                        ArrayList<Pastpupil>   pastpupils,
                        ArrayList<Event>  events,
                        ArrayList<Guardian> Guardians) {
        this.principal = principal;
        this.Admin    = Admin;
        this.vicePrincipals = vicePrincipals;
        this.teachers = teachers;
        this.students = students;
        this.pastpupils = pastpupils;
        this.events         = events;
        this.guardians      = Guardians;
    }

    public String adVP(String admissionNo , String name,
                       String res,String NIC){
        if (vicePrincipals.size() >= 4)
            throw new IllegalArgumentException(
                    "Maximum of 4 Vice Principals allowed. " +
                            "Remove one before adding another.");

        if (findUser(admissionNo) != null)
            throw new IllegalArgumentException(
                    "ID '" + admissionNo + "' already exists.");
        if (NIC == null || NIC.isBlank())
            throw new IllegalArgumentException("Vice Principal NIC cannot be blank.");

        vicePrincipals.add(new VicePrincipal(
                admissionNo, name, NIC, res, NIC));

        return "Vice Principal '" + name + "' added. " +
                "Default password is their NIC. " +
                "(" + vicePrincipals.size() + "/4 slots used)";

    }
    public String removeVP(String admissionNo) {
        for (int i = 0; i < vicePrincipals.size(); i++) {
            if (vicePrincipals.get(i).getUsername().equals(admissionNo)) {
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
                .append(vicePrincipals.size()).append("/4) =================\n");
        for (VicePrincipal vp : vicePrincipals) {
            sb.append("  ID: ").append(vp.getUsername())
                    .append(" | Name: ").append(vp.getName())
                    .append(" | Area: ").append(vp.getRes())
                    .append("\n");
        }
        sb.append("  ============================================");
        return sb.toString();
    }

    public String appointSectionalHead(String teacherAdmNo, String section) {
        section = section.toUpperCase();
        if (!section.equals(PRIMARY) && !section.equals(MIDDLE) &&
                !section.equals(UPPER))
            throw new IllegalArgumentException(
                    "Invalid section. Use: PRIMARY, MIDDLE, or UPPER.");

        Teacher teacher = findTeacher(teacherAdmNo);
        if (teacher == null)
            throw new IllegalArgumentException(
                    "No teacher found with admission number '" + teacherAdmNo + "'.");

        // Check if section already has a head — remove first if so
        for (Teacher T : teachers) {
            if (T.SectionHead() && section.equals(T.getSection())) {
                T.removeSectionalHead();
                break;
            }
        }
        teacher.appointedSectionalHead(section);
        return "Teacher '" + teacher.getName() + "' appointed as " +
                section + " Section Head.";
    }
    public String removeSectionalHead(String teacherAdmNo) {
        Teacher teacher = findTeacher(teacherAdmNo);
        if (teacher == null)
            throw new IllegalArgumentException(
                    "No teacher found with ID '" + teacherAdmNo + "'.");
        if (!teacher.SectionHead())
            throw new IllegalArgumentException(
                    teacher.getName() + " is not currently a sectional head.");

        String section = teacher.getSection();
        teacher.removeSectionalHead();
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
                if (t.SectionHead() && section.equals(t.getSection())) {
                    sb.append(t.getName())
                            .append(" (").append(t.getUsername()).append(")");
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

    public String addTeacher(String admissionNo, String name,
                             String subject, String NIC) {
        if (findUser(admissionNo) != null)
            throw new IllegalArgumentException(
                    "Admission No '" + admissionNo + "' already exists.");
        if (NIC == null || NIC.isBlank())
            throw new IllegalArgumentException("Teacher NIC cannot be blank.");

        teachers.add(new Teacher(admissionNo, name, NIC, subject, NIC));
        return "Teacher '" + name + "' added. Default password is their NIC.";
    }

    public String addStudent(String admissionNo, String name,
                             int grade, String NIC) {
        if (findUser(admissionNo) != null)
            throw new IllegalArgumentException(
                    "Admission No '" + admissionNo + "' already exists.");
        if (grade < 1 || grade > 13)
            throw new IllegalArgumentException("Grade must be between 1 and 13.");

        String password;
        String nic;

        if (NIC == null || NIC.isBlank() ||
                NIC.equalsIgnoreCase("N/A")) {
            password = admissionNo;
            nic = null;
        } else {
            password = NIC;
            nic = NIC;
        }

        students.add(new Student(admissionNo, name, password, grade, nic));
        return "Student '" + name + "' added. " +
                (nic != null ? "Default password is their NIC."
                        : "⚠ No NIC. Add guardian to set default password.");
    }


    public String addGuardian(String STID, String name, String career,
                              String address, String role,
                              String phoneNo, String NIC) {
        Student student = findStudent(STID);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with admission number '" + STID + "'.");
        if (NIC == null || NIC.isBlank())
            throw new IllegalArgumentException("Guardian NIC cannot be blank.");
        if (!phoneNo.matches("\\d{10}"))
            throw new IllegalArgumentException(
                    "Telephone must be 10 digits. You entered: '" + phoneNo + "'");

        // FIX: Parse String inputs to correct types (int for phone, long for NIC)
        int parsedPhone = Integer.parseInt(phoneNo);
        long parsedNIC = Long.parseLong(NIC);

        String guardianId = String.format("G%03d", guardians.size() + 1);
        guardians.add(new Guardian(guardianId, STID, name, career,
                address, role, parsedPhone, parsedNIC));

        String msg = "Guardian '" + name + "' added for '" + student.getName() + "'.";
        if (!student.hasNIC()) {
            student.passwordSet(NIC);
            msg += " Student password updated to guardian's NIC.";
        }
        return msg;
    }

    public String viewGuardiansForStudent(String STID) {
        Student student = findStudent(STID);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with admission number '" + STID + "'.");

        StringBuilder sb = new StringBuilder();
        sb.append("\n  Guardians for: ").append(student.getName()).append("\n");
        boolean found = false;
        for (Guardian g : guardians) {
            if (g.getSTID().equals(STID)) {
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
        sb.append("\n  === ALL GUARDIAN RECORDS ============\n");
        for (Guardian g : guardians) sb.append(g).append("\n");
        sb.append("=========================================");
        return sb.toString();
    }

    public String StudentToPastPupil(String admissionNo, int leavingYear) {
        Student student = findStudent(admissionNo);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with admission number '" + admissionNo + "'.");

        pastpupils.add(new Pastpupil(
                student.getAdmissionNo(), student.getName(),
                student.getPassword(), leavingYear,
                student.getNIC(), "STUDENT"));

        students.removeIf(s -> s.getUsername().equals(admissionNo));
        return "Student '" + student.getName() +
                "' moved to Past Pupils (Year: " + leavingYear + ").";
    }

    public String TeacherToPastPupil(String admissionNo, int leavingYear) {
        Teacher teacher = findTeacher(admissionNo);
        if (teacher == null)
            throw new IllegalArgumentException(
                    "No teacher found with admission number '" + admissionNo + "'.");

        pastpupils.add(new Pastpupil(
                teacher.getAdmissionNo(), teacher.getName(),
                teacher.getPassword(), leavingYear,
                teacher.getNIC(), "TEACHER"));

        teachers.removeIf(T -> T.getUsername().equals(admissionNo));
        return "Teacher '" + teacher.getName() +
                "' moved to Past Pupils (Year: " + leavingYear + ").";
    }


    public String deleteUser(String username) {
        for (int i = 0; i < teachers.size(); i++) {
            if (teachers.get(i).getUsername().equals(username)) {
                String name = teachers.get(i).getName();
                teachers.remove(i);
                return "Teacher '" + name + "' deleted.";
            }
        }


        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getUsername().equals(username)) {
                String name = students.get(i).getName();
                students.remove(i);
                return "Student '" + name + "' deleted.";
            }
        }
        for (int i = 0; i < pastpupils.size(); i++) {
            if (pastpupils.get(i).getUsername().equals(username)) {
                String name = pastpupils.get(i).getName();
                pastpupils.remove(i);
                return "Past Pupil '" + name + "' deleted.";
            }
        }
        throw new IllegalArgumentException("No user found with ID '" + username + "'.");
    }

    public String searchUser(String username) {
        User found = findUser(username);
        if (found == null)
            throw new IllegalArgumentException(
                    "No user found with ID '" + username + "'.");

        StringBuilder sb = new StringBuilder();
        sb.append("\n  ── User Found ──────────────────\n");
        sb.append("  ID   : ").append(found.getUsername()).append("\n");
        sb.append("  Name : ").append(found.getName()).append("\n");
        sb.append("  Role : ").append(found.getRole()).append("\n");
        sb.append("  NIC  : ").append(
                found.getNIC() != null ? found.getNIC() : "N/A").append("\n");

        if (found instanceof VicePrincipal)
            sb.append("  Area : ").append(
                    ((VicePrincipal) found).getRes());
        else if (found instanceof Teacher) {
            Teacher t = (Teacher) found;
            sb.append("  Subject : ").append(t.getSubject());
            if (t.SectionHead())
                sb.append("\n  Head of : ").append(t.getSection()).append(" SECTION");
        } else if (found instanceof Student)
            sb.append("  Grade : ").append(((Student) found).getGrade());
        else if (found instanceof Pastpupil)
            sb.append("  Grad Year : ").append(
                    ((Pastpupil) found).getLyear());

        sb.append("\n  ----------------------------------");
        return sb.toString();
    }

    public String viewAllUsers() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ALL USERS IN SYSTEM ===============\n");

        sb.append("\n  PRINCIPAL\n");
        sb.append("  ").append(principal).append("\n");

        sb.append("\n  ADMIN\n");
        sb.append("  ").append(Admin).append("\n");

        sb.append("\n  VICE PRINCIPALS (").append(vicePrincipals.size()).append("/4)\n");
        if (vicePrincipals.isEmpty()) sb.append("  (none)\n");
        else for (VicePrincipal v : vicePrincipals)
            sb.append("  ").append(v).append("\n");

        sb.append("\n  TEACHERS (").append(teachers.size()).append(")\n");
        if (teachers.isEmpty()) sb.append("  (none)\n");
        else for (Teacher t : teachers)
            sb.append("  ").append(t).append("\n");

        sb.append("\n  STUDENTS (").append(students.size()).append(")\n");
        if (students.isEmpty()) sb.append("  (none)\n");
        else for (Student s : students)
            sb.append("  ").append(s).append("\n");

        sb.append("\n  PAST PUPILS (").append(pastpupils.size()).append(")\n");
        if (pastpupils.isEmpty()) sb.append("  (none)\n");
        else for (Pastpupil p : pastpupils)
            sb.append("  ").append(p).append("\n");

        sb.append("============================================");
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
        sb.append("\n ===== SCHEDULED EVENTS ================\n");
        for (Event e : events) {
            sb.append(e).append("\n");
            sb.append("    Description: ").append(e.getDes()).append("\n");
        }
        sb.append(" ========================================");
        return sb.toString();
    }

    public String deleteEvent(String EID) {
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getEID().equalsIgnoreCase(EID)) {
                String title = events.get(i).getEname();
                events.remove(i);
                return "Event '" + title + "' deleted.";
            }
        }
        throw new IllegalArgumentException(
                "No event found with ID '" + EID + "'.");
    }

    // ================================================================
    // SECTION 5 — SYSTEM SUMMARY
    // ================================================================

    public String getSystemSummary() {
        int total = 1 + 1 + vicePrincipals.size() + teachers.size() +
                students.size() + pastpupils.size();
        return "\n  ══ SYSTEM SUMMARY ════════════════════" +
                "\n  Principal     : 1" +
                "\n  Admin         : 1" +
                "\n  Vice Principals: " + vicePrincipals.size() + "/4" +
                "\n  Teachers      : " + teachers.size() +
                "\n  Students      : " + students.size() +
                "\n  Past Pupils   : " + pastpupils.size() +
                "\n  Guardians     : " + guardians.size() +
                "\n  ─────────────────────────────────────" +
                "\n  Total Users   : " + total +
                "\n  Events        : " + events.size() +
                "\n  ══════════════════════════════════════";
    }

    // ================================================================
    // PUBLIC + PRIVATE HELPERS
    // ================================================================

    public User findUser(String userId) {
        if (principal.getUsername().equals(userId))   return principal;
        if (Admin.getUsername().equals(userId)) return Admin;
        for (VicePrincipal vp : vicePrincipals)
            if (vp.getUsername().equals(userId)) return vp;
        for (Teacher t   : teachers)
            if (t.getUsername().equals(userId)) return t;
        for (Student s   : students)
            if (s.getUsername().equals(userId)) return s;
        for (Pastpupil p : pastpupils)
            if (p.getUsername().equals(userId)) return p;
        return null;
    }

    private Student findStudent(String id) {
        for (Student s : students)
            if (s.getUsername().equals(id)) return s;
        return null;
    }

    private Teacher findTeacher(String id) {
        for (Teacher t : teachers)
            if (t.getUsername().equals(id)) return t;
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