package com.mixquestions;

public class PersonCopy_Called {
	  public static void main(String[] args) {
	        PersonCopy p1 = new PersonCopy("Swaraj");
	        PersonCopy p2 = new PersonCopy(p1);

	        System.out.println("Original: " + p1.name);
	        System.out.println("Copy: " + p2.name);
	    }
}
