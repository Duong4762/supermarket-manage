package com.demo.assignment.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DAO {
    protected Connection con;

    public DAO() {
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection("jdbc:postgresql://ep-lucky-art-a1c5lber-pooler.ap-southeast-1.aws.neon.tech/pttk?user=neondb_owner&password=npg_qXjH8ECk5Msv&sslmode=require&channelBinding=require");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
