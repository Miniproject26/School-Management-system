package com.uni;

public class Admin extends User{

    private String dep; //department

    public Admin(String password,String dep){
        super("admin","Administor",password,"ADMIN","N/A");
        this.dep=dep;
    }

    public String getDep() {return dep;}

    @Override
    public void DB() {
        System.out.println("==================================");
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("         ADMIN DASHBOARD          ");
        System.out.println("    Welcome,"+ name);
        System.out.println("    Department  : " + dep);
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("==================================");
    }
}
