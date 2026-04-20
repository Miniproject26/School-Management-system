package com.school;

public abstract class User {

    protected String userId;
    protected String name;
    protected String password;
    protected String role;
    protected String nicNumber; // Added — may be null for young students

    public User(String userId, String name, String password,
                String role, String nicNumber) {
        this.userId    = userId;
        this.name      = name;
        this.password  = password;
        this.role      = role;
        this.nicNumber = nicNumber;
    }

    public String getUserId()    { return userId; }
    public String getName()      { return name; }
    public String getPassword()  { return password; }
    public String getRole()      { return role; }
    public String getNicNumber() { return nicNumber; }

    // Password change — used by all roles
    public void setPassword(String newPassword) { this.password = newPassword; }

    public abstract void showDashboard();

    @Override
    public String toString() {
        return "[" + role + "] ID: " + userId + " | Name: " + name +
                " | NIC: " + (nicNumber != null ? nicNumber : "N/A");
    }
}