package com.flickfinder.dao;

import com.flickfinder.model.Movie;
import com.flickfinder.model.Person;
import com.flickfinder.util.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PersonDAO {

	// for the must have requirements, you will need to implement the following
	// methods:
	// - getAllPeople()
	// - getPersonById(int id)
	// you will add further methods for the more advanced tasks; however, ensure your have completed 
	// the must have requirements before you start these.  

    public List<Person> getAllPeople() {
        List<Person> people = new ArrayList<>();
        String sql = "SELECT * FROM PEOPLE LIMIT 50";

        try (Connection conn = Database.getInstance().getConnection();
        	     Statement stmt = conn.createStatement();
        	     ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                people.add(new Person(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("birthYear")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return people;
    }

    public Person getPersonById(int id) {
        String sql = "SELECT * FROM PEOPLE WHERE id = ?";
        try (Connection conn = Database.getInstance().getConnection();
        	     PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Person(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("birthYear")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public List<Movie> getMoviesStarringPerson(int personId) {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT m.id, m.title, m.year FROM MOVIES m " +
                     "JOIN STARS s ON m.id = s.movieId WHERE s.personId = ?";

        try (Connection conn = Database.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, personId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                movies.add(new Movie(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getInt("year")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return movies;
    }
}

