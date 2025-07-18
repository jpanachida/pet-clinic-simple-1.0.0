
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GeneratedCode {

    private final AppointmentRepository appointmentRepository;

    @Autowired
    public GeneratedCode(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public String getAppointmentsForToday() {
        List<Appointment> appointments = appointmentRepository.findAll()
                .stream()
                .filter(a -> a.getDate().isEqual(LocalDate.now()))
                .collect(Collectors.toList());

        return appointments.stream()
                .map(appointment -> "Appointment " + (appointments.indexOf(appointment) + 1))
                .collect(Collectors.joining("\n"));
    }
}


