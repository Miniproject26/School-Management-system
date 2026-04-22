package com.school;

// Stores ONE mark entry for ONE student in ONE subject
public class MarkRecord {

    private String studentId;
    private String studentName;
    private String subject;
    private double mark;         // 0.0 to 100.0
    private String enteredBy;   // Teacher's name

    public MarkRecord(String studentId, String studentName,
                      String subject, double mark, String enteredBy) {
        this.studentId   = studentId;
        this.studentName = studentName;
        this.subject     = subject;
        this.mark        = mark;
        this.enteredBy   = enteredBy;
    }

    public String getStudentId()   { return studentId; }
    public String getStudentName() { return studentName; }
    public String getSubject()     { return subject; }
    public double getMark()        { return mark; }
    public String getEnteredBy()   { return enteredBy; }

    @Override
    public String toString() {
        return "  Subject: " + subject +
                " | Student: " + studentName +
                " | Mark: " + mark + "/100" +
                " | By: " + enteredBy;
    }
}