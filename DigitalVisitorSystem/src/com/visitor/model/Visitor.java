package com.visitor.model;

public class Visitor {
	 private String name;
	    private String purpose;
	    private String contact;

	    public Visitor(String name, String purpose, String contact) {
	        this.name = name;
	        this.purpose = purpose;
	        this.contact = contact;
	    }

	    public String getName() {
	    	return name;
	    	}
	    public String getPurpose() {
	    	return purpose;
	    	}
	    public String getContact() {
	    	return contact; 
	    	}
	

}
