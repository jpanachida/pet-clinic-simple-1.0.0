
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
    void testGetAppointmentsForToday_EmptySchedule() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of());

        GeneratedCode generatedCode = new GeneratedCode();
        String appointmentsForToday = generatedCode.getAppointmentsForToday();

        assertNotNull(appointmentsForToday);
        assertTrue(appointmentsForToday.isEmpty());
    }

    @Test
    void testGetAppointmentsForToday_SingleAppointment() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of(new Appointment(null, null, LocalDate.now(), LocalTime.now())));

        GeneratedCode generatedCode = new GeneratedCode();
        String appointmentsForToday = generatedCode.getAppointmentsForToday();

        assertNotNull(appointmentsForToday);
        assertTrue(appointmentsForToday.contains("Appointment 1"));
    }

    @Test
    void testGetAppointmentsForToday_MultipleAppointments() {
        AppointmentRepository appointmentRepository = Mockito.mock(AppointmentRepository.class);
        Mockito.when(appointmentRepository.findAll()).thenReturn(List.of(
                new Appointment(null, null, LocalDate.now(), LocalTime.now()),
                new Appointment(null, null, LocalDate.now().plusDays(1), LocalTime.now().plusHours(2)),
                new Appointment(null, null, LocalDate.now().plusDays(2), LocalTime.now().minusHours(1))
        ));

        GeneratedCode generatedCode = new GeneratedCode();
        String appointmentsForToday = generatedCode.getAppointmentsForToday();

        assertNotNull(appointmentsForToday);
        assertTrue(appointmentsForToday.contains("Appointment 1"));
        assertTrue(appointmentsForToday.contains("Appointment 2"));
    }

    @Test
    void testGetAppointmentsForToday_NullRepository() {
        GeneratedCode generatedCode = new GeneratedCode(); // No mock repository provided

        assertThrows(NullPointerException.class, () -> generatedCode.getAppointmentsForToday());
    }
}


