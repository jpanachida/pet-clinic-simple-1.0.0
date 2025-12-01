
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class GeneratedCode {

    @Autowired
    private AppointmentRepository appointmentRepository;

    public String getAppointmentsForToday() {
        List<Appointment> appointments = (List<Appointment>) appointmentRepository.findAll();
        return String.join("\n", appointments.stream().map(a -> a.getPet().getName() + " with " + a.getVet().getName()).toList());
    }
}
