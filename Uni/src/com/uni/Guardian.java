package com.uni;

public class Guardian {

    private String GID;
    private String STID;
    private String name;
    private String career;
    private String address;
    private String G_role;
    private int phoneNo;
    private long NIC;

    public Guardian(String GID, String STID, String name, String career, String address, String G_role, int phoneNo, long NIC) {
        this.GID = GID;
        this.STID = STID;
        this.name = name;
        this.address = address;
        this.career = career;
        this.G_role = G_role;
        this.phoneNo = phoneNo;
        this.NIC = NIC;
    }

    public String getGID() {return GID;}
    public String getSTID() {return STID;}
    public String getName() {return name;}
    public String getCareer() {return career;}
    public String getAddress() {return address;}
    public String getG_role() {return G_role;}
    public String getPhoneNo() {return String.valueOf(phoneNo);}
    public long getNIC() {return NIC;}

    @Override
    public String toString() {
        return "\n -----------------------Guardian Record-----------------------" +
                " \n        Guardian NO           : " + GID +
                " \n        Student Admission No  : " + STID +
                " \n        Name                  : " + name +
                " \n        Role                  : " + G_role +
                " \n        Career                : " + career +
                " \n        Address               : " + address +
                " \n        Phone No              : " + phoneNo +
                " \n        NIC(use only numbers) : " + NIC +
                "\n --------------------------------------------------------------";
    }
}