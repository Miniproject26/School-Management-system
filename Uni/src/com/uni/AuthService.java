package com.uni;

import java.util.ArrayList;

public class AuthService {

    private Principal principal;
    private Admin Admin;
    private ArrayList<VicePrincipal> VicePrincipal;
    private ArrayList<Teacher> teachers;
    private ArrayList<Student> students;
    private ArrayList<Pastpupil> pastpupils;

    public AuthService(Principal principal,
                       Admin Admin,
                       ArrayList<VicePrincipal> VicePrincipal,
                       ArrayList<Teacher> teachers,
                       ArrayList<Student> students,
                       ArrayList<Pastpupil> pastpupils) {
        this.principal = principal;
        this.Admin = Admin;
        this.VicePrincipal = VicePrincipal;
        this.teachers = teachers;
        this.students = students;
        this.pastpupils = pastpupils;
    }

    public User login(String username, String password) {
        if (principal.getUsername().equals(username) &&
                principal.getPassword().equals(password))
            return principal;

        if (Admin.getUsername().equals(username) && Admin.getPassword().equals(password))
            return Admin;

        for (VicePrincipal v : VicePrincipal)
            if (v.getUsername().equals(username) && v.getPassword().equals(password))
                return v;

        for (Teacher T: teachers)
            if (T.getUsername().equals(username) && T.getPassword().equals(password))
                return T;

        for (Student S: students)
            if (S.getUsername().equals(username) && S.getPassword().equals(password))
                return S;

        for (Pastpupil P: pastpupils)
            if (P.getUsername().equals(username) && P.getPassword().equals(password))
                return P;

        return null;
    }
}