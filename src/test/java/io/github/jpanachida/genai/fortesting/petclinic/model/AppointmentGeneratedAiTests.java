package io.github.jpanachida.genai.fortesting.petclinic.model;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentGeneratedAiTests {
    private Pet pet;
    private Vet vet;
    private LocalDate date;
    private LocalTime time;
    private Appointment appointment;

    @BeforeEach
    void setUp() {
        pet = new Pet("Buddy");
        vet = new Vet("Dr. Smith");
        date = LocalDate.now();
        time = LocalTime.of(10, 30);
        appointment = new Appointment(pet, vet, date, time);
    }

    @Test
    void testGetPet() {
        // GIVEN - An appointment object is created
        // WHEN - The pet associated with the appointment is retrieved
        // THEN - The retrieved pet should be equal to the pet used in the appointment creation
        assertEquals(pet, appointment.getPet());
    }

    @Test
    void testGetVet() {
        // GIVEN - An appointment object is created
        // WHEN - The vet associated with the appointment is retrieved
        // THEN - The retrieved vet should be equal to the vet used in the appointment creation
        assertEquals(vet, appointment.getVet());
    }

    @Test
    void testGetDate() {
        // GIVEN - An appointment object is created
        // WHEN - The date of the appointment is retrieved
        // THEN - The retrieved date should be equal to the date used in the appointment creation
        assertEquals(date, appointment.getDate());
    }

    @Test
    void testGetTime() {
        // GIVEN - An appointment object is created
        // WHEN - The time of the appointment is retrieved
        // THEN - The retrieved time should be equal to the time used in the appointment creation
        assertEquals(time, appointment.getTime());
    }
}
