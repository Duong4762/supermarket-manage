package com.demo.assignment.dao;

import com.demo.assignment.model.Customer;

import java.sql.SQLException;

public class CustomerDAO extends DAO{

    public CustomerDAO() {
        super();
    }

    public boolean register(Customer customer) {
        try {
            String sql = "INSERT INTO tblMember (name, username, password, birth, location, email, phone, role) VALUES (?, ?, ?, ?, ?, ?, ?, 'customer')";
            var ps = con.prepareStatement(sql);
            
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getUsername());
            ps.setString(3, customer.getPassword());
            ps.setDate(4, new java.sql.Date(customer.getBirth().getTime()));
            ps.setString(5, customer.getLocation());
            ps.setString(6, customer.getEmail());
            ps.setString(7, customer.getPhone());
            
            int result = ps.executeUpdate();
            ps.close();
            con.close();
            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
