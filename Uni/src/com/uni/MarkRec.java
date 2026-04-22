package com.uni;

public class MarkRec {

    private String STID;
    private String STName;
    private String Subject;
    private double Mark;
    private String enterBy;

    public MarkRec(String STID, String STName, String Subject, double Mark, String enterBy) {
        this.STID = STID;
        this.STName = STName;
        this.Subject = Subject;
        this.Mark = Mark;
        this.enterBy = enterBy;
    }

    public String getSTID() {return STID;}
    public String getSTName() {return STName;}
    public String getSubject() {return Subject;}
    public double getMark() {return Mark;}
    public String getEnterBy() {return enterBy;}

    @Override
    public String toString() {
        return " Subject:"+ Subject+
                "| Student :"+ STName+
                "| Mark :"+ Mark+
                "| EnterBy :"+ enterBy;
    }

}
