
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import java.time.LocalDate; 

public class GeneratedCode {

    private final AppointmentRepository appointmentRepository;

    public GeneratedCode(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public String getAppointmentsForToday() {
        Iterable<Appointment> appointments = appointmentRepository.findAll();
        StringBuilder sb = new StringBuilder();
        for (Appointment appointment : appointments) {
            if (appointment.getDate().isEqual(LocalDate.now())) { 
                sb.append(appointment.getPet().getName()).append(" - ").append(appointment.getVet().getName()).append("\n");
            }
        }
        return sb.toString();
    }
}
