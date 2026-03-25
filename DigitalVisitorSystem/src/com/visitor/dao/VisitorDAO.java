package com.visitor.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.visitor.db.DBConnection;
import com.visitor.model.Visitor;

public class VisitorDAO {
	 public void addVisitor(Visitor v) {
	        try {
	            Connection con = DBConnection.getConnection();
	            String sql = "INSERT INTO visitors(name, purpose, contact) VALUES (?, ?, ?)";
	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, v.getName());
	            ps.setString(2, v.getPurpose());
	            ps.setString(3, v.getContact());

	            ps.executeUpdate();
	            System.out.println("Visitor added successfully!");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public void viewVisitors() {
	        try {
	            Connection con = DBConnection.getConnection();
	            String sql = "SELECT * FROM visitors";
	            PreparedStatement ps = con.prepareStatement(sql);

	            ResultSet rs = ps.executeQuery();

	            while (rs.next()) {
	                System.out.println(
	                    rs.getInt("id") + " | " +
	                    rs.getString("name") + " | " +
	                    rs.getString("purpose") + " | " +
	                    rs.getString("contact") + " | " +
	                    rs.getTimestamp("entry_time")
	                );
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
