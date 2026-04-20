package com.school;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;

public class StudentService {

    private ArrayList<AttendanceRecord> attendanceRecords;
    private ArrayList<MarkRecord>       markRecords;
    private ArrayList<Assignment>       assignments;

    public StudentService(ArrayList<AttendanceRecord> attendanceRecords,
                          ArrayList<MarkRecord>       markRecords,
                          ArrayList<Assignment>       assignments) {
        this.attendanceRecords = attendanceRecords;
        this.markRecords       = markRecords;
        this.assignments       = assignments;
    }

    public String viewMyAttendance(String studentId) {
        ArrayList<AttendanceRecord> mine = new ArrayList<>();
        for (AttendanceRecord r : attendanceRecords)
            if (r.getStudentId().equals(studentId)) mine.add(r);

        if (mine.isEmpty()) return "  No attendance records found for your account.";

        int present = 0, absent = 0, late = 0, earlyDep = 0;
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ MY ATTENDANCE RECORDS ═════════════\n");

        for (AttendanceRecord r : mine) {
            sb.append(r).append("\n");
            switch (r.getStatus()) {
                case "PRESENT":        present++;  break;
                case "ABSENT":         absent++;   break;
                case "LATE_ARRIVAL":   late++;     break;
                case "EARLY_DEPARTURE":earlyDep++; break;
                case "LATE_AND_EARLY": late++; earlyDep++; break;
            }
        }

        int total = mine.size();
        double rate = ((double)(total - absent) / total) * 100;

        sb.append("  ─────────────────────────────────────\n");
        sb.append(String.format(
                "  Present: %d | Absent: %d | Late: %d | Early Dep: %d%n",
                present, absent, late, earlyDep));
        sb.append(String.format("  Attendance Rate: %.1f%%%n", rate));
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    public String viewMyMarks(String studentId) {
        ArrayList<MarkRecord> mine = new ArrayList<>();
        for (MarkRecord r : markRecords)
            if (r.getStudentId().equals(studentId)) mine.add(r);

        if (mine.isEmpty()) return "  No marks recorded for your account yet.";

        double total = 0;
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ MY MARKS ══════════════════════════\n");
        for (MarkRecord r : mine) {
            sb.append(r).append("\n");
            total += r.getMark();
        }
        double average = total / mine.size();
        sb.append("  ─────────────────────────────────────\n");
        sb.append(String.format("  Average Mark: %.1f/100%n", average));
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    public String viewAvailableAssignments(String studentId) {
        if (assignments.isEmpty()) return "  No assignments posted yet.";
        StringBuilder sb = new StringBuilder();
        sb.append("\n  ══ AVAILABLE ASSIGNMENTS ═════════════\n");
        boolean any = false;
        for (Assignment a : assignments) {
            if (!a.hasStudentSubmitted(studentId)) {
                sb.append(a).append("\n");
                any = true;
            }
        }
        if (!any) return "  You have submitted all posted assignments!";
        sb.append("  ══════════════════════════════════════");
        return sb.toString();
    }

    public String submitAssignment(String studentId, String studentName,
                                   String assignmentId, String filePath,
                                   String submittedDate) {
        Assignment assignment = null;
        for (Assignment a : assignments)
            if (a.getAssignmentId().equalsIgnoreCase(assignmentId)) {
                assignment = a; break;
            }

        if (assignment == null)
            throw new IllegalArgumentException(
                    "No assignment found with ID '" + assignmentId + "'.");
        if (assignment.hasStudentSubmitted(studentId))
            throw new IllegalArgumentException(
                    "You have already submitted '" + assignment.getTitle() + "'.");
        if (filePath.isBlank())
            throw new IllegalArgumentException("File path cannot be blank.");

        try {
            DateTimeFormatter fmt = DateTimeFormatter
                    .ofPattern("uuuu-MM-dd")
                    .withResolverStyle(ResolverStyle.STRICT);
            LocalDate.parse(submittedDate, fmt);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Invalid date: '" + submittedDate + "'. Use YYYY-MM-DD.");
        }

        assignment.addSubmission(new StudentSubmission(
                studentId, studentName, assignmentId, filePath, submittedDate));

        return "Assignment '" + assignment.getTitle() + "' submitted: " + filePath;
    }
}