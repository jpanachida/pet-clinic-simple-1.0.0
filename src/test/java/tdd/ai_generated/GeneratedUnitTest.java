
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


class GeneratedUnitTest {

    @Test
    void testGetAppointmentsForToday_EmptyAppointments() {
        AppointmentRepository appointmentRepository = mock(AppointmentRepository.class);
        List<Appointment> appointments = new ArrayList<>();
        when(appointmentRepository.findAll()).thenReturn(appointments);

        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);

        String result = generatedCode.getAppointmentsForToday();
        assertEquals("", result);
    }

    @Test
    void testGetAppointmentsForToday_MultipleAppointments() {
        AppointmentRepository appointmentRepository = mock(AppointmentRepository.class);
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(null, null, LocalDate.now(), LocalTime.now()));
        appointments.add(new Appointment(null, null, LocalDate.now().plusDays(1), LocalTime.now()));
        when(appointmentRepository.findAll()).thenReturn(appointments);

        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);

        String result = generatedCode.getAppointmentsForToday();
        assertNotNull(result);
        assertTrue(result.contains("Appointment 1"));
    }

    @Test
    void testGetAppointmentsForToday_FutureAppointments() {
        AppointmentRepository appointmentRepository = mock(AppointmentRepository.class);
        List<Appointment> appointments = new ArrayList<>();
        appointments.add(new Appointment(null, null, LocalDate.now().plusDays(2), LocalTime.now()));
        when(appointmentRepository.findAll()).thenReturn(appointments);

        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);

        String result = generatedCode.getAppointmentsForToday();
        assertEquals("", result);
    }

    @Test
    void testGetAppointmentsForToday_NullAppointments() {
        AppointmentRepository appointmentRepository = mock(AppointmentRepository.class);
        when(appointmentRepository.findAll()).thenReturn(null);

        GeneratedCode generatedCode = new GeneratedCode();
        generatedCode.setAppointmentRepository(appointmentRepository);

        String result = generatedCode.getAppointmentsForToday();
        assertEquals("", result);
    }
}


