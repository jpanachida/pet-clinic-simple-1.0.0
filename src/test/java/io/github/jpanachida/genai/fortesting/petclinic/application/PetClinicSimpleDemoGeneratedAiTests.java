package io.github.jpanachida.genai.fortesting.petclinic.application;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import static org.mockito.Mockito.mock;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.model.Pet;
import io.github.jpanachida.genai.fortesting.petclinic.model.Vet;
import io.github.jpanachida.genai.fortesting.petclinic.service.PetClinicCenter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;


class PetClinicSimpleDemoGeneratedAiTests {

    @Mock
    private PetClinicCenter petClinicCenter;

    @InjectMocks
    private PetClinicSimpleDemo demo;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRun() {
        // GIVEN
        Pet pet = new Pet("Burek");
        Vet vet = new Vet("Zyrardo");
        Appointment appointment = new Appointment(pet, vet, LocalDate.now(), LocalTime.now());

        // WHEN
        demo.run();

        // THEN
        assertNotNull(appointment);
    }
}
