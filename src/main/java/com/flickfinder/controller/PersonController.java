package com.flickfinder.controller;

import com.flickfinder.dao.PersonDAO;
import com.flickfinder.model.Movie;
import com.flickfinder.model.Person;
import io.javalin.http.Context;

import java.util.List;

public class PersonController {

	private final PersonDAO personDao;

	public PersonController(PersonDAO personDao) {
		this.personDao = personDao;
	}

	public void getAllPeople(Context ctx) {
		List<Person> people = personDao.getAllPeople();
		ctx.json(people);
	}

	public void getPersonById(Context ctx) {
		int id = Integer.parseInt(ctx.pathParam("id"));
		Person person = personDao.getPersonById(id);

		if (person != null) {
			ctx.json(person);
		} else {
			ctx.status(404).result("Person not found");
		}
	}
	public void getMoviesStarringPerson(Context ctx) {
		int id = Integer.parseInt(ctx.pathParam("id"));
		List<Movie> movies = personDao.getMoviesStarringPerson(id);
		if (movies.isEmpty()) {
			ctx.status(404).result("No movies found for this person");
		} else {
			ctx.json(movies);
		}
	}
}
