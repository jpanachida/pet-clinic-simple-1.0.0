
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GeneratedUnitTest {

    @Test
    void testGetAppointmentsForToday_EmptyRepository() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of());
        GeneratedCode generatedCode = new GeneratedCode();
        String appointmentsForToday = generatedCode.getAppointmentsForToday();
        assertEquals("", appointmentsForToday);
    }

    @Test
    void testGetAppointmentsForToday_SingleAppointment() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of(new Appointment(null, null, LocalDate.now(), LocalTime.now())));
        GeneratedCode generatedCode = new GeneratedCode();
        String appointmentsForToday = generatedCode.getAppointmentsForToday();
        assertEquals("Appointment 1", appointmentsForToday);
    }

    @Test
    void testGetAppointmentsForToday_MultipleAppointments() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of(new Appointment(null, null, LocalDate.now(), LocalTime.now()), new Appointment(null, null, LocalDate.now(), LocalTime.now())));
        GeneratedCode generatedCode = new GeneratedCode();
        String appointmentsForToday = generatedCode.getAppointmentsForToday();
        assertEquals("Appointment 1, Appointment 2", appointmentsForToday);
    }

    @Test
    void testGetAppointmentsForToday_NullAppointments() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(null);
        GeneratedCode generatedCode = new GeneratedCode();
        String appointmentsForToday = generatedCode.getAppointmentsForToday();
        assertEquals("", appointmentsForToday);
    }

    @Test
    void testGetAppointmentsForToday_ExceptionThrown() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenThrow(new RuntimeException("Error fetching appointments"));
        GeneratedCode generatedCode = new GeneratedCode();
        assertThrows(RuntimeException.class, () -> generatedCode.getAppointmentsForToday());
    }

}


