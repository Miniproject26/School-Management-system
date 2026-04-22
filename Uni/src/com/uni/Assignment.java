package com.uni;

import java.util.ArrayList;

public class Assignment {
    private String AID; //assignment id
    private String AName; //assignment name
    private String des; // description
    private String dueDate;
    private String postedBy;
    private String subject;

    //
    private ArrayList<StudSub> sub;

    public Assignment(String AID, String AName, String des, String dueDate,
                      String postedBy, String subject) {
        this.AID = AID;
        this.AName = AName;
        this.des = des;
        this.dueDate = dueDate;
        this.postedBy = postedBy;
        this.subject = subject;
        this.sub = new ArrayList<>();
    }

    public String getAID() { return AID; }
    public String getAName() { return AName; }
    public String getDes() { return des; }
    public String getDueDate() { return dueDate; }
    public String getPostedBy() { return postedBy; }
    public String getSubject() { return subject; }
    public ArrayList<StudSub> getSub() { return sub; }

    public void addSubmission(StudSub submission) {
        sub.add(submission);
    }

    public boolean hasSub(String STID){
        for (StudSub x : sub){
            if (x.getSTID().equals(STID))return true;
        }
        return false;
    }

    @Override
    public String toString(){
        return "["+ AID +"]" + AName+
                " | Subject :"+subject+
                " | Due :"+ dueDate+
                " | Posted by :"+postedBy+
                " | Submissions :"+sub.size();

    }

}
