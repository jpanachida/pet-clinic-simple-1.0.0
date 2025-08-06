package io.github.jpanachida.genai.fortesting.petclinic.repository;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.model.Pet;
import io.github.jpanachida.genai.fortesting.petclinic.model.Vet;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class AppointmentRepositoryGeneratedAiTests {
    private AppointmentRepository repository;

    @BeforeEach
    void setUp() {
        repository = new AppointmentRepository();
    }

    @Test
    void testSave() {
        // GIVEN
        Pet pet = new Pet("Buddy");
        Vet vet = new Vet("Dr. Smith");
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.of(10, 30);
        Appointment appointment = new Appointment(pet, vet, date, time);

        // WHEN
        repository.save(appointment);

        // THEN
        assertEquals(1, repository.findAll().size());
    }

    @Test
    void testFindAll() {
        // GIVEN
        Pet pet = new Pet("Buddy");
        Vet vet = new Vet("Dr. Smith");
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.of(10, 30);
        Appointment appointment = new Appointment(pet, vet, date, time);
        repository.save(appointment);

        // WHEN
        List<Appointment> appointments = repository.findAll();

        // THEN
        assertEquals(1, appointments.size());
    }
}