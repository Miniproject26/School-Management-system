package com.school;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;

public class TeacherService {

    private static final LocalTime LATE_THRESHOLD      = LocalTime.of(7, 30);
    private static final LocalTime EARLY_DEP_THRESHOLD = LocalTime.of(13, 30);

    private ArrayList<Student>          students;
    private ArrayList<AttendanceRecord> attendanceRecords;
    private ArrayList<MarkRecord>       markRecords;
    private ArrayList<Assignment>       assignments;

    public TeacherService(ArrayList<Student>          students,
                          ArrayList<AttendanceRecord> attendanceRecords,
                          ArrayList<MarkRecord>       markRecords,
                          ArrayList<Assignment>       assignments) {
        this.students          = students;
        this.attendanceRecords = attendanceRecords;
        this.markRecords       = markRecords;
        this.assignments       = assignments;
    }

    // ================================================================
    // SECTION 1 — ATTENDANCE (updated with time logic)
    // ================================================================

    public String listStudents() {
        if (students.isEmpty()) return "  No students registered.";
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ REGISTERED STUDENTS ═══════════════\n");
        for (Student s : students) {
            sb.append("  ID: ").append(s.getUserId())
                    .append(" | Name: ").append(s.getName())
                    .append(" | Grade: ").append(s.getGrade()).append("\n");
        }
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    public Student findStudentById(String studentId) {
        for (Student s : students)
            if (s.getUserId().equals(studentId)) return s;
        return null;
    }

    // Mark arrival — auto-detects PRESENT vs LATE_ARRIVAL
    public String markArrival(String studentId, String date,
                              String arrivalTime, String markedBy) {
        Student student = findStudentById(studentId);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with ID '" + studentId + "'.");

        validateDate(date);
        LocalTime arrival = parseTime(arrivalTime);

        // Duplicate check
        for (AttendanceRecord r : attendanceRecords) {
            if (r.getStudentId().equals(studentId) && r.getDate().equals(date))
                throw new IllegalArgumentException(
                        "Arrival for " + student.getName() +
                                " on " + date + " already recorded.");
        }

        // Auto-determine status based on time
        String status = arrival.isAfter(LATE_THRESHOLD) ? "LATE_ARRIVAL" : "PRESENT";

        attendanceRecords.add(new AttendanceRecord(
                studentId, student.getName(), date,
                status, markedBy, arrivalTime, null));

        return "Arrival marked: " + student.getName() +
                " → " + status + " at " + arrivalTime;
    }

    // Mark departure — auto-detects EARLY_DEPARTURE
    public String markDeparture(String studentId, String date,
                                String departureTime, String markedBy) {
        Student student = findStudentById(studentId);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with ID '" + studentId + "'.");

        LocalTime departure = parseTime(departureTime);

        // Find existing record for today
        for (AttendanceRecord r : attendanceRecords) {
            if (r.getStudentId().equals(studentId) && r.getDate().equals(date)) {
                r.setDepartureTime(departureTime);

                // If leaving before 13:30 and currently PRESENT → EARLY_DEPARTURE
                if (departure.isBefore(EARLY_DEP_THRESHOLD) &&
                        r.getStatus().equals("PRESENT")) {
                    r.setStatus("EARLY_DEPARTURE");
                }
                // If late arrival AND early departure
                if (departure.isBefore(EARLY_DEP_THRESHOLD) &&
                        r.getStatus().equals("LATE_ARRIVAL")) {
                    r.setStatus("LATE_AND_EARLY");
                }

                return "Departure marked: " + student.getName() +
                        " → " + r.getStatus() + " left at " + departureTime;
            }
        }
        throw new IllegalArgumentException(
                "No arrival record found for " + student.getName() +
                        " on " + date + ". Mark arrival first.");
    }

    // Mark absent directly (no time needed)
    public String markAbsent(String studentId, String date, String markedBy) {
        Student student = findStudentById(studentId);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with ID '" + studentId + "'.");

        validateDate(date);

        for (AttendanceRecord r : attendanceRecords)
            if (r.getStudentId().equals(studentId) && r.getDate().equals(date))
                throw new IllegalArgumentException(
                        "Attendance for " + student.getName() +
                                " on " + date + " already recorded.");

        attendanceRecords.add(new AttendanceRecord(
                studentId, student.getName(), date,
                "ABSENT", markedBy, null, null));

        return "Marked ABSENT: " + student.getName() + " on " + date;
    }

    public String viewAllAttendance() {
        if (attendanceRecords.isEmpty()) return "  No attendance records yet.";
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ ALL ATTENDANCE RECORDS ════════════\n");
        for (AttendanceRecord r : attendanceRecords) sb.append(r).append("\n");
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    // ================================================================
    // SECTION 2 — MARKS
    // ================================================================

    public String enterMark(String studentId, String subject,
                            double mark, String enteredBy) {
        Student student = findStudentById(studentId);
        if (student == null)
            throw new IllegalArgumentException(
                    "No student found with ID '" + studentId + "'.");
        if (mark < 0 || mark > 100)
            throw new IllegalArgumentException(
                    "Mark must be between 0 and 100. You entered: " + mark);

        markRecords.removeIf(r ->
                r.getStudentId().equals(studentId) &&
                        r.getSubject().equalsIgnoreCase(subject));

        markRecords.add(new MarkRecord(
                studentId, student.getName(), subject, mark, enteredBy));

        return "Mark recorded: " + student.getName() +
                " → " + subject + ": " + mark + "/100";
    }

    public String viewAllMarks() {
        if (markRecords.isEmpty()) return "  No mark records yet.";
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ ALL MARK RECORDS ══════════════════\n");
        for (MarkRecord r : markRecords) sb.append(r).append("\n");
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    // ================================================================
    // SECTION 3 — ASSIGNMENTS
    // ================================================================

    private String generateAssignmentId() {
        return String.format("ASN%03d", assignments.size() + 1);
    }

    public String postAssignment(String title, String description,
                                 String dueDate, String postedBy,
                                 String subject) {
        if (title.isBlank())
            throw new IllegalArgumentException("Assignment title cannot be blank.");
        validateDate(dueDate);
        String id = generateAssignmentId();
        assignments.add(new Assignment(id, title, description,
                dueDate, postedBy, subject));
        return "Assignment '" + title + "' posted with ID: " + id;
    }

    public String viewAllAssignments() {
        if (assignments.isEmpty()) return "  No assignments posted yet.";
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ ALL ASSIGNMENTS ═══════════════════\n");
        for (Assignment a : assignments) sb.append(a).append("\n");
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    public String viewSubmissions(String assignmentId) {
        Assignment found = findAssignmentById(assignmentId);
        if (found == null)
            throw new IllegalArgumentException(
                    "No assignment found with ID '" + assignmentId + "'.");
        if (found.getSubmissions().isEmpty())
            return "  No submissions yet for: " + found.getTitle();

        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ SUBMISSIONS FOR: ")
                .append(found.getTitle()).append(" ════\n");
        for (StudentSubmission s : found.getSubmissions())
            sb.append(s).append("\n");
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    public ArrayList<Assignment> getAssignments() { return assignments; }

    public Assignment findAssignmentById(String assignmentId) {
        for (Assignment a : assignments)
            if (a.getAssignmentId().equalsIgnoreCase(assignmentId)) return a;
        return null;
    }

    // ================================================================
    // PRIVATE HELPERS
    // ================================================================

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

    // Parses "HH:mm" — throws clear error if format is wrong
    private LocalTime parseTime(String time) {
        try {
            return LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm"));
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Invalid time: '" + time + "'. Use HH:mm (e.g. 07:45 or 13:20).");
        }
    }
}