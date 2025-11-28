
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeneratedUnitTest {

    @Test
    void testSaveAndFind() {
        // GIVEN
        AppointmentRepository repository = new AppointmentRepository();
        Appointment appointment = new Appointment(null, null, LocalDate.now(), LocalTime.now());

        // WHEN
        repository.save(appointment);
        Iterable<Appointment> appointments = repository.findAll();

        // THEN
        assertTrue(appointments.iterator().hasNext());
    }
}


