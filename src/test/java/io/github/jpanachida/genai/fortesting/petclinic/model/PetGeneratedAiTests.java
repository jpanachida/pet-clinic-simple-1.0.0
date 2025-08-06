package io.github.jpanachida.genai.fortesting.petclinic.model;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PetGeneratedAiTests {
    private Pet pet;

    @BeforeEach
    void setUp() {
        pet = new Pet("Buddy");
    }

    @Test
    void testGetName() {
        // GIVEN - A Pet object with the name "Buddy"
        // WHEN - The getName method is called on the Pet object
        String actualName = pet.getName();
        // THEN - The returned name should be "Buddy"
        assertEquals("Buddy", actualName);
    }
}
