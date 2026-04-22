package com.uni;

public class StudSub {

    private String STID;
    private String SName;
    private String AID;
    private String filepath;
    private String subDate;

    public StudSub(String STID, String SName, String AID, String filepath, String subDate) {
        this.STID = STID;
        this.SName = SName;
        this.AID = AID;
        this.filepath = filepath;
        this.subDate = subDate;

    }

    public String getSTID() {return STID;}
    public String getSName() {return SName;}
    public String getAID() {return AID;}
    public String getFilepath() {return filepath;}
    public String getSubDate() {return subDate;}

    @Override
    public String toString() {
        return " Student:"+SName+
                "| File :"+filepath+
                "| Submitted:"+subDate;
    }

}
