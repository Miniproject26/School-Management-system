package com.school;

import java.util.ArrayList;

public class AuthService {

    private Principal              principal;
    private Admin                  singleAdmin;
    private ArrayList<VicePrincipal> vicePrincipals;
    private ArrayList<Teacher>     teachers;
    private ArrayList<Student>     students;
    private ArrayList<PastPupil>   pastPupils;

    public AuthService(Principal              principal,
                       Admin                  singleAdmin,
                       ArrayList<VicePrincipal> vicePrincipals,
                       ArrayList<Teacher>     teachers,
                       ArrayList<Student>     students,
                       ArrayList<PastPupil>   pastPupils) {
        this.principal      = principal;
        this.singleAdmin    = singleAdmin;
        this.vicePrincipals = vicePrincipals;
        this.teachers       = teachers;
        this.students       = students;
        this.pastPupils     = pastPupils;
    }

    public User login(String userId, String password) {

        if (principal.getUserId().equals(userId) &&
                principal.getPassword().equals(password))
            return principal;

        if (singleAdmin.getUserId().equals(userId) &&
                singleAdmin.getPassword().equals(password))
            return singleAdmin;

        for (VicePrincipal vp : vicePrincipals)
            if (vp.getUserId().equals(userId) &&
                    vp.getPassword().equals(password)) return vp;

        for (Teacher t : teachers)
            if (t.getUserId().equals(userId) &&
                    t.getPassword().equals(password)) return t;

        for (Student s : students)
            if (s.getUserId().equals(userId) &&
                    s.getPassword().equals(password)) return s;

        for (PastPupil p : pastPupils)
            if (p.getUserId().equals(userId) &&
                    p.getPassword().equals(password)) return p;

        return null;
    }
}