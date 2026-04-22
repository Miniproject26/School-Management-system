package com.uni;

public class VicePrincipal extends User{

    private String admissionNo;
    private String res; //responsibilities

    public VicePrincipal(String admissionNo, String name, String password, String res, String NIC) {
        super(admissionNo,name,password,"VICE PRINCIPAL",NIC);
        this.admissionNo = admissionNo;
        this.res = res;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }
    public String getRes(){return res;}

    @Override
    public void DB(){
        System.out.println("==================================");
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("      VICE PRINCIPAL DASHBOARD    ");
        System.out.println("    Welcome,"+ name);
        System.out.println("    Area : " + res);
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("==================================");
    }
}
