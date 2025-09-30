package com.example.teamproject;

import java.io.Serializable;

public class UserInfo implements Serializable {
    private String name;
    private String age;
    private String address;
    private String gender;
    private String require;
    private String caution;
    private String cost;

    public UserInfo(String name, String age, String address, String gender, String require, String caution, String cost) {
        this.name = name;
        this.age = age;
        this.address = address;
        this.gender = gender;
        this.require = require;
        this.caution = caution;
        this.cost = cost;
    }

    public String getName() { return name; }
    public String getAge() { return age; }
    public String getAddress() { return address; }
    public String getGender() { return gender; }
    public String getRequire() { return require; }
    public String getCaution() { return caution; }
    public String getCost() { return cost; }
}
