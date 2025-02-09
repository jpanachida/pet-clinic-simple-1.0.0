package io.github.jpanachida.genai.fortesting.petclinic.service;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.model.Pet;
import io.github.jpanachida.genai.fortesting.petclinic.model.Vet;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;

@ExtendWith(MockitoExtension.class)
public class PetClinicCenterTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @Test
    public void scheduleAppointment() {
        // given
        PetClinicCenter petClinicCenter = new PetClinicCenter(appointmentRepository);
        Pet pet = new Pet("test-pet-name");
        Vet vet = new Vet("test-vet-name");
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();
        Appointment appointment = new Appointment(pet, vet, today, now);

        // when
        petClinicCenter.scheduleAppointment(appointment);

        // then
        Mockito.verify(appointmentRepository).save(appointment);
    }
}