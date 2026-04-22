package com.uni;

public class Principal extends User {

    public Principal(String password) {super("principal","principal",password,"PRINCIPAL","N/A"); }

    @Override
    public void DB(){
        System.out.println("==================================");
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("        PRINCIPAL DASHBOARD       ");
        System.out.println("     Welcome,"+ name);
        System.out.println("++++++++++++++++++++++++++++++++++");
        System.out.println("==================================");
    }
}
