package com.uni;

public class Pastpupil extends User{
    private int Lyear; //Year that they leave
    private String admissionNo;
    private String P_role;  // previous role

    public Pastpupil (String admissionNo ,String name ,String password,int Lyear, String NIC, String P_role){
        super(admissionNo,name,password,"PASTPUPIL",NIC);
        this.admissionNo = admissionNo;
        this.Lyear = Lyear;
        this.P_role = P_role;
    }

    public int getLyear() {return Lyear;}
    public String getAdmissionNo() {return admissionNo;}
    public String getP_role() {return P_role;}

    @Override
    public void DB(){
        System.out.println("==================================");
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("        STUDENT DASHBOARD         ");
        System.out.println("    Welcome,"+ name);
        System.out.println("  Admission No     : " + admissionNo);
        System.out.println("  Year of Leave    : " + Lyear);
        System.out.println("  Previous Role    : " + P_role);
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("==================================");
    }
}
