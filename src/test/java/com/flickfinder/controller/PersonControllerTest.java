package com.flickfinder.controller;

import com.flickfinder.dao.PersonDAO;
import com.flickfinder.model.Person;
import io.javalin.http.Context;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;

import static org.mockito.Mockito.*;

/**
 * TODO: Implement this class
 */
class PersonControllerTest {
	@Test
    public void testGetAllPeople() {
        PersonDAO dao = mock(PersonDAO.class);
        when(dao.getAllPeople()).thenReturn(Collections.singletonList(new Person(1, "Alice", 1990)));

        Context ctx = mock(Context.class);
        PersonController controller = new PersonController(dao);
        controller.getAllPeople(ctx);

        verify(ctx).json(any());
    }

    @Test
    public void testGetPersonByIdFound() {
        PersonDAO dao = mock(PersonDAO.class);
        when(dao.getPersonById(1)).thenReturn(new Person(1, "Alice", 1990));

        Context ctx = mock(Context.class);
        when(ctx.pathParam("id")).thenReturn("1");

        PersonController controller = new PersonController(dao);
        controller.getPersonById(ctx);

        verify(ctx).json(any());
    }

    @Test
    public void testGetPersonByIdNotFound() {
        PersonDAO dao = mock(PersonDAO.class);
        when(dao.getPersonById(999)).thenReturn(null);

        Context ctx = mock(Context.class);
        when(ctx.pathParam("id")).thenReturn("999");

        PersonController controller = new PersonController(dao);
        controller.getPersonById(ctx);

        verify(ctx).status(404);
        verify(ctx).result("Person not found");
    }
}