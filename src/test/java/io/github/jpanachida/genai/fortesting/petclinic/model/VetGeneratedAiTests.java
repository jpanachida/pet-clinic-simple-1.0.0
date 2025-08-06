package io.github.jpanachida.genai.fortesting.petclinic.model;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VetGeneratedAiTests {
    private Vet vet;

    @BeforeEach
    void setUp() {
        vet = new Vet("John Doe");
    }

    @Test
    void testGetName() {
        // GIVEN - A Vet object is created.
        // WHEN - The name of the Vet is retrieved.
        String actualName = vet.getName();
        // THEN - The retrieved name should be "John Doe".
        assertEquals("John Doe", actualName);
    }
}
