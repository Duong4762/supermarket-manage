package com.demo.assignment.model;

import java.util.Date;

public class Member {
    private int id;
    private String name;
    private String username;
    private String password;
    private Date birth;
    private String location;
    private String email;
    private String phone;

    public Member(int id, String name, String username, String password, Date birth, String location, String email, String phone) {
        this.id = id;
        this.name = name;
        this.username = username;
        this.password = password;
        this.birth = birth;
        this.location = location;
        this.email = email;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Date getBirth() {
        return birth;
    }

    public String getLocation() {
        return location;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
}
