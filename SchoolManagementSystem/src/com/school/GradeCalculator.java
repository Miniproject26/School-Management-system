package com.school;

// A utility class — all methods are static so you never need to
// create a GradeCalculator object. Just call GradeCalculator.getGrade(85)
// from anywhere in the project.
public class GradeCalculator {

    // ================================================================
    // getGrade() — converts a numeric mark to a letter grade
    // ================================================================
    public static String getGrade(double mark) {
        if (mark < 0 || mark > 100) return "INVALID";
        if (mark >= 90) return "A+";
        if (mark >= 75) return "A";
        if (mark >= 60) return "B";
        if (mark >= 50) return "C";
        if (mark >= 40) return "D";
        return "F";
    }

    // getGradeDescription() — returns the full label for the grade
    public static String getGradeDescription(String grade) {
        switch (grade) {
            case "A+": return "High Distinction";
            case "A":  return "Distinction";
            case "B":  return "Merit";
            case "C":  return "Credit";
            case "D":  return "Pass";
            case "F":  return "Fail";
            default:   return "Unknown";
        }
    }

    // getGradePoints() — converts grade to GPA-style points (0.0 – 4.0)
    // Used to calculate overall student GPA in reports
    public static double getGradePoints(String grade) {
        switch (grade) {
            case "A+": return 4.0;
            case "A":  return 3.7;
            case "B":  return 3.0;
            case "C":  return 2.0;
            case "D":  return 1.0;
            case "F":  return 0.0;
            default:   return 0.0;
        }
    }

    // isPassing() — quick check if a mark is a passing grade
    public static boolean isPassing(double mark) {
        return mark >= 40;
    }

    // formatMarkLine() — builds a consistent display line for any mark
    // Example output:  "  Mathematics    :  85.0/100  →  A  (Distinction)"
    public static String formatMarkLine(String subject, double mark) {
        String grade = getGrade(mark);
        String desc  = getGradeDescription(grade);
        return String.format("  %-20s:  %5.1f/100  →  %-3s (%s)",
                subject, mark, grade, desc);
    }
}