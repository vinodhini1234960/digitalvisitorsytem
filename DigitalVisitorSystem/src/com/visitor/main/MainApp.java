package com.visitor.main;
import java.util.Scanner;

import com.visitor.dao.VisitorDAO;
import com.visitor.model.Visitor;

public class MainApp {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        VisitorDAO dao = new VisitorDAO();

	        while (true) {
	            System.out.println("\n--- Visitor Management System ---");
	            System.out.println("1. Add Visitor");
	            System.out.println("2. View Visitors");
	            System.out.println("3. Exit");
	            System.out.print("Enter choice: ");

	            int choice = sc.nextInt();
	            sc.nextLine(); // consume newline

	            switch (choice) {
	                case 1:
	                    System.out.print("Enter Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Enter Purpose: ");
	                    String purpose = sc.nextLine();

	                    System.out.print("Enter Contact: ");
	                    String contact = sc.nextLine();

	                    Visitor v = new Visitor(name, purpose, contact);
	                    dao.addVisitor(v);
	                    break;

	                case 2:
	                    dao.viewVisitors();
	                    break;

	                case 3:
	                    System.out.println("Exiting...");
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }
	    }

	}


