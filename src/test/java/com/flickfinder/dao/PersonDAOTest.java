package com.flickfinder.dao;

import com.flickfinder.model.Person;
import com.flickfinder.util.Database;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TODO: Implement this class
 */
class PersonDAOTest {
	
	@BeforeAll
    public static void setup() throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:sqlite::memory:");
        Statement stmt = conn.createStatement();
        stmt.execute("CREATE TABLE PEOPLE (id INTEGER PRIMARY KEY, name TEXT, birthYear INTEGER)");
        stmt.execute("INSERT INTO PEOPLE (id, name, birthYear) VALUES (1, 'Alice', 1990), (2, 'Bob', 1985)");
        Database.getInstance(conn);
    }

    @Test
    public void testGetAllPeople() {
        PersonDAO dao = new PersonDAO();
        List<Person> people = dao.getAllPeople();
        assertEquals(2, people.size());
    }

    @Test
    public void testGetPersonById() {
        PersonDAO dao = new PersonDAO();
        Person person = dao.getPersonById(1);
        assertNotNull(person);
        assertEquals("Alice", person.getName());
    }

    @Test
    public void testGetPersonByInvalidId() {
        PersonDAO dao = new PersonDAO();
        Person person = dao.getPersonById(999);
        assertNull(person);
    }
}