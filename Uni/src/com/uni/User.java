package com.uni;

public abstract class User {

    protected String username;
    protected String password;
    protected String name;
    protected String role;
    protected String NIC; //National Identity Card Number

    public User(String username, String name, String password, String role, String NIC) {
        this.username = username;
        this.password = password;
        this.name = name;
        this.role = role;
        this.NIC = NIC;
    }

    public String getUsername() {return username; }
    public String getPassword() {return password;}
    public String getName() {return name;}
    public String getRole() {return role;}
    public String getNIC() {return NIC;}

    public void passwordSet(String newPassword) { this.password= newPassword;}

    public abstract void DB();

    @Override
    public String toString() {
        return "[" + role +"] ID: " + username + "| Name :" + name + "|NIC: " +(NIC != null? NIC : "N/A");
    }
}