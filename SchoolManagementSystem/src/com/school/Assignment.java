package com.school;

import java.util.ArrayList;

// Stores ONE assignment posted by a teacher.
// Also holds a list of StudentSubmission objects inside it.
public class Assignment {

    private String assignmentId;
    private String title;
    private String description;
    private String dueDate;         // Format: YYYY-MM-DD
    private String postedBy;        // Teacher's name
    private String subject;

    // Each assignment carries its own list of submissions
    private ArrayList<StudentSubmission> submissions;

    public Assignment(String assignmentId, String title, String description,
                      String dueDate, String postedBy, String subject) {
        this.assignmentId = assignmentId;
        this.title        = title;
        this.description  = description;
        this.dueDate      = dueDate;
        this.postedBy     = postedBy;
        this.subject      = subject;
        this.submissions  = new ArrayList<>(); // Start with empty submissions
    }

    public String getAssignmentId()                        { return assignmentId; }
    public String getTitle()                               { return title; }
    public String getDescription()                         { return description; }
    public String getDueDate()                             { return dueDate; }
    public String getPostedBy()                            { return postedBy; }
    public String getSubject()                             { return subject; }
    public ArrayList<StudentSubmission> getSubmissions()   { return submissions; }

    // Called when a student submits — adds to this assignment's list
    public void addSubmission(StudentSubmission submission) {
        submissions.add(submission);
    }

    // Check if a specific student has already submitted
    public boolean hasStudentSubmitted(String studentId) {
        for (StudentSubmission s : submissions) {
            if (s.getStudentId().equals(studentId)) return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return "  [" + assignmentId + "] " + title +
                " | Subject: " + subject +
                " | Due: " + dueDate +
                " | Posted by: " + postedBy +
                " | Submissions: " + submissions.size();
    }
}