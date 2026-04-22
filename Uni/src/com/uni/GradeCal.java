package com.uni;

public class GradeCal {

    public static String getGrade(double m){
        if (m < 0 || m > 100) return "INVALID";
        if (m >= 75) return "A";
        if (m >= 65 && m < 75) return "B";
        if (m >= 50 && m < 65) return "C";
        if (m >= 35 && m < 50) return "S";
        return "F";
    }

    public static String getRemarks(String G) {
        switch (G){
            case "A": return "Excellent";
            case "B": return "very Good";
            case "C": return "Good";
            case "S": return "Poor";
            case "F": return "Very Poor";
            default: return "Unknown";
        }
    }

    public static boolean pass(double m){
        return m >= 35;
    }

    public static String Mline(String Subject, double m){
        String g = getGrade(m);
        String d = getRemarks(g);
        // Corrected %5.if to %5.1f
        return String.format(" %-20s: %5.1f/100 -> %-3s (%s)", Subject, m, g, d);
    }
}