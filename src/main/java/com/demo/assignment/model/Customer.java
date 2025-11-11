package com.demo.assignment.model;

import java.util.Date;

public class Customer extends Member{
    public Customer(int id, String name, String username, String password, Date birth, String location, String email, String phone) {
        super(id, name, username, password, birth, location, email, phone);
    }
}
