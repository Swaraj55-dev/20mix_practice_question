package com.mixquestions;

public class PersonCopy {
	String name;

    PersonCopy(String name) {
        this.name = name;
    }

    PersonCopy(PersonCopy p) {
        this.name = p.name;
    }
}
