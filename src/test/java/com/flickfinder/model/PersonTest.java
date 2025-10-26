package com.flickfinder.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * 
 * TODO: Implement this class
 * 
 */

class PersonTest {
    @Test
    public void testPersonConstructorAndGetters() {
        Person person = new Person(1, "Alice", 1990);

        assertEquals(1, person.getId());
        assertEquals("Alice", person.getName());
        assertEquals(1990, person.getBirthYear());
    }
}