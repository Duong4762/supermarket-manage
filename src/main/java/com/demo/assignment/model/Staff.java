package com.demo.assignment.model;

import java.util.Date;

public class Staff extends Member{
    private String position;

    public Staff(int id, String name, String username, String password, Date birth, String location, String email, String phone) {
        super(id, name, username, password, birth, location, email, phone);
    }
}
