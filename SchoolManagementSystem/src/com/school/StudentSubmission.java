package com.school;

// Stores ONE student's submission for ONE assignment.
// File upload is simulated by storing the file path as a String.
public class StudentSubmission {

    private String studentId;
    private String studentName;
    private String assignmentId;
    private String filePath;        // e.g. "C:/Users/Kamal/homework.pdf"
    private String submittedDate;   // Format: YYYY-MM-DD

    public StudentSubmission(String studentId, String studentName,
                             String assignmentId, String filePath,
                             String submittedDate) {
        this.studentId     = studentId;
        this.studentName   = studentName;
        this.assignmentId  = assignmentId;
        this.filePath      = filePath;
        this.submittedDate = submittedDate;
    }

    public String getStudentId()    { return studentId; }
    public String getStudentName()  { return studentName; }
    public String getAssignmentId() { return assignmentId; }
    public String getFilePath()     { return filePath; }
    public String getSubmittedDate(){ return submittedDate; }

    @Override
    public String toString() {
        return "  Student: " + studentName +
                " | File: " + filePath +
                " | Submitted: " + submittedDate;
    }
}