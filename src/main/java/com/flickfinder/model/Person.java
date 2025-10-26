package com.flickfinder.model;

/**
 * A person in the movie database.
 * 
 * @TODO: Implement this class
 */
public class Person {

	private int id;
	private String name;
	private int birthYear;
	
	public Person(int id, String name, int birthYear) {
		this.id = id;
		this.name = name;
		this.birthYear = birthYear;
		
	}
	
	public int getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public int getBirthYear() {
		return birthYear;
	}
}
