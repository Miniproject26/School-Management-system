package com.school;

import java.util.ArrayList;

public class ReportService {

    private ArrayList<Student>          students;
    private ArrayList<Teacher>          teachers;
    private ArrayList<VicePrincipal>    vicePrincipals;
    private ArrayList<PastPupil>        pastPupils;
    private ArrayList<AttendanceRecord> attendanceRecords;
    private ArrayList<MarkRecord>       markRecords;
    private ArrayList<Assignment>       assignments;
    private ArrayList<Event>            events;

    public ReportService(ArrayList<Student>          students,
                         ArrayList<Teacher>          teachers,
                         ArrayList<VicePrincipal>    vicePrincipals,
                         ArrayList<PastPupil>        pastPupils,
                         ArrayList<AttendanceRecord> attendanceRecords,
                         ArrayList<MarkRecord>       markRecords,
                         ArrayList<Assignment>       assignments,
                         ArrayList<Event>            events) {
        this.students          = students;
        this.teachers          = teachers;
        this.vicePrincipals    = vicePrincipals;
        this.pastPupils        = pastPupils;
        this.attendanceRecords = attendanceRecords;
        this.markRecords       = markRecords;
        this.assignments       = assignments;
        this.events            = events;
    }

    public String generateStudentReportCard(String studentId,
                                            String studentName, int grade) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════════╗\n");
        sb.append("║           STUDENT REPORT CARD            ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append(String.format("║  Name   : %-32s║%n", studentName));
        sb.append(String.format("║  ID     : %-32s║%n", studentId));
        sb.append(String.format("║  Grade  : %-32s║%n", grade));
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append("║  ACADEMIC PERFORMANCE                    ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");

        ArrayList<MarkRecord> myMarks = getMarksForStudent(studentId);
        if (myMarks.isEmpty()) {
            sb.append("║  No marks recorded yet.                  ║\n");
        } else {
            double totalMarks = 0, totalPoints = 0;
            int failCount = 0;
            for (MarkRecord r : myMarks) {
                sb.append(String.format("║ %-43s║%n",
                        GradeCalculator.formatMarkLine(r.getSubject(), r.getMark())));
                totalMarks  += r.getMark();
                totalPoints += GradeCalculator.getGradePoints(
                        GradeCalculator.getGrade(r.getMark()));
                if (!GradeCalculator.isPassing(r.getMark())) failCount++;
            }
            double average  = totalMarks / myMarks.size();
            double gpa      = totalPoints / myMarks.size();
            String avgGrade = GradeCalculator.getGrade(average);
            sb.append("╠══════════════════════════════════════════╣\n");
            sb.append(String.format("║  Average Mark : %-26s║%n",
                    String.format("%.1f/100  →  %s (%s)", average, avgGrade,
                            GradeCalculator.getGradeDescription(avgGrade))));
            sb.append(String.format("║  GPA          : %-26s║%n",
                    String.format("%.2f / 4.00", gpa)));
            if (failCount > 0)
                sb.append(String.format(
                        "║  ⚠ Failed Subjects : %-21s║%n", failCount));
        }

        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append("║  ATTENDANCE SUMMARY                      ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        int present = 0, absent = 0, late = 0, earlyDep = 0;
        for (AttendanceRecord r : attendanceRecords) {
            if (r.getStudentId().equals(studentId)) {
                switch (r.getStatus()) {
                    case "PRESENT":         present++;  break;
                    case "ABSENT":          absent++;   break;
                    case "LATE_ARRIVAL":    late++;     break;
                    case "EARLY_DEPARTURE": earlyDep++; break;
                    case "LATE_AND_EARLY":  late++; earlyDep++; break;
                }
            }
        }
        int total = present + absent + late + earlyDep;
        if (total == 0) {
            sb.append("║  No attendance records yet.              ║\n");
        } else {
            double rate = ((double)(total - absent) / total) * 100;
            sb.append(String.format("║  Present : %-31s║%n", present));
            sb.append(String.format("║  Absent  : %-31s║%n", absent));
            sb.append(String.format("║  Late    : %-31s║%n", late));
            sb.append(String.format("║  Early D : %-31s║%n", earlyDep));
            sb.append(String.format("║  Rate    : %-31s║%n",
                    String.format("%.1f%%", rate)));
            if (rate < 75)
                sb.append("║  ⚠ WARNING: Attendance below 75%         ║\n");
        }

        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append("║  ASSIGNMENTS                             ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        int submitted = 0;
        for (Assignment a : assignments)
            if (a.hasStudentSubmitted(studentId)) submitted++;
        if (assignments.isEmpty())
            sb.append("║  No assignments posted yet.              ║\n");
        else
            sb.append(String.format("║  Submitted : %d / %-27s║%n",
                    submitted, assignments.size() + " posted"));

        sb.append("╚══════════════════════════════════════════╝\n");
        return sb.toString();
    }

    public String generateClassReport(String subject, String teacherName) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════════╗\n");
        sb.append("║        CLASS PERFORMANCE REPORT          ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append(String.format("║  Subject : %-31s║%n", subject));
        sb.append(String.format("║  Teacher : %-31s║%n", teacherName));
        sb.append("╠══════════════════════════════════════════╣\n");

        ArrayList<MarkRecord> subjectMarks = new ArrayList<>();
        for (MarkRecord r : markRecords)
            if (r.getSubject().equalsIgnoreCase(subject)) subjectMarks.add(r);

        if (subjectMarks.isEmpty()) {
            sb.append("║  No marks recorded for this subject yet. ║\n");
            sb.append("╚══════════════════════════════════════════╝\n");
            return sb.toString();
        }

        double highest = Double.MIN_VALUE, lowest = Double.MAX_VALUE, total = 0;
        String topStudent = "", lowStudent = "";
        for (MarkRecord r : subjectMarks) {
            sb.append(String.format("║  %-15s %5.1f/100  →  %-10s║%n",
                    r.getStudentName(), r.getMark(),
                    GradeCalculator.getGrade(r.getMark())));
            total += r.getMark();
            if (r.getMark() > highest) { highest = r.getMark(); topStudent = r.getStudentName(); }
            if (r.getMark() < lowest)  { lowest  = r.getMark(); lowStudent = r.getStudentName(); }
        }
        double average  = total / subjectMarks.size();
        String avgGrade = GradeCalculator.getGrade(average);
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append(String.format("║  Class Average : %-25s║%n",
                String.format("%.1f  →  %s", average, avgGrade)));
        sb.append(String.format("║  Highest Mark  : %-25s║%n",
                String.format("%.1f  (%s)", highest, topStudent)));
        sb.append(String.format("║  Lowest Mark   : %-25s║%n",
                String.format("%.1f  (%s)", lowest, lowStudent)));
        sb.append(String.format("║  Total Students: %-25s║%n", subjectMarks.size()));
        sb.append("╚══════════════════════════════════════════╝\n");
        return sb.toString();
    }

    public String generateSystemReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════════╗\n");
        sb.append("║           FULL SYSTEM REPORT             ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");

        int totalUsers = 2 + vicePrincipals.size() + teachers.size() +
                students.size() + pastPupils.size();
        sb.append("║  USER SUMMARY                            ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append(String.format("║  Principal      : %-24s║%n", 1));
        sb.append(String.format("║  Admin          : %-24s║%n", 1));
        sb.append(String.format("║  Vice Principals: %-24s║%n",
                vicePrincipals.size() + "/4"));
        sb.append(String.format("║  Teachers       : %-24s║%n", teachers.size()));
        sb.append(String.format("║  Students       : %-24s║%n", students.size()));
        sb.append(String.format("║  Past Pupils    : %-24s║%n", pastPupils.size()));
        sb.append(String.format("║  Total Users    : %-24s║%n", totalUsers));
        sb.append(String.format("║  Events         : %-24s║%n", events.size()));

        // Sectional Heads summary
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append("║  SECTIONAL HEADS                         ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        String[] sections = {"PRIMARY", "MIDDLE", "UPPER"};
        for (String section : sections) {
            String headName = "Not appointed";
            for (Teacher t : teachers)
                if (t.isSectionalHead() && section.equals(t.getSection())) {
                    headName = t.getName(); break;
                }
            sb.append(String.format("║  %-8s Head : %-25s║%n", section, headName));
        }

        // Attendance overview
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append("║  ATTENDANCE OVERVIEW                     ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        if (attendanceRecords.isEmpty()) {
            sb.append("║  No attendance data yet.                 ║\n");
        } else {
            int present = 0;
            for (AttendanceRecord r : attendanceRecords)
                if (r.getStatus().equals("PRESENT")) present++;
            double rate = ((double) present / attendanceRecords.size()) * 100;
            sb.append(String.format("║  Total Records : %-25s║%n",
                    attendanceRecords.size()));
            sb.append(String.format("║  Overall Rate  : %-25s║%n",
                    String.format("%.1f%%", rate)));
        }

        // Top students
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append("║  TOP PERFORMING STUDENTS                 ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        if (markRecords.isEmpty()) {
            sb.append("║  No mark data yet.                       ║\n");
        } else {
            for (Student s : students) {
                ArrayList<MarkRecord> sMarks = getMarksForStudent(s.getUserId());
                if (!sMarks.isEmpty()) {
                    double total = 0;
                    for (MarkRecord r : sMarks) total += r.getMark();
                    double avg   = total / sMarks.size();
                    String grade = GradeCalculator.getGrade(avg);
                    sb.append(String.format(
                            "║  %-15s  Avg: %5.1f  Grade: %-6s║%n",
                            s.getName(), avg, grade));
                }
            }
        }

        // Assignments
        sb.append("╠══════════════════════════════════════════╣\n");
        sb.append("║  ASSIGNMENT SUMMARY                      ║\n");
        sb.append("╠══════════════════════════════════════════╣\n");
        if (assignments.isEmpty()) {
            sb.append("║  No assignments posted yet.              ║\n");
        } else {
            for (Assignment a : assignments)
                sb.append(String.format("║  %-20s  Submissions: %-6s║%n",
                        a.getTitle(),
                        a.getSubmissions().size() + "/" + students.size()));
        }
        sb.append("╚══════════════════════════════════════════╝\n");
        return sb.toString();
    }

    private ArrayList<MarkRecord> getMarksForStudent(String studentId) {
        ArrayList<MarkRecord> result = new ArrayList<>();
        for (MarkRecord r : markRecords)
            if (r.getStudentId().equals(studentId)) result.add(r);
        return result;
    }
}