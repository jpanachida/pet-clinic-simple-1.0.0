
package tdd.ai_generated;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.repository.AppointmentRepository;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;

class GeneratedCode {

    public Iterable<Appointment> getAppointmentsForToday(AppointmentRepository appointmentRepository) {
        Iterable<Appointment> appointments = appointmentRepository.findAll();
        return filterAppointmentsByDate(appointments);
    }

    private Iterable<Appointment> filterAppointmentsByDate(Iterable<Appointment> appointments) {
        Iterator<Appointment> iterator = appointments.iterator();
        List<Appointment> filteredAppointments = new java.util.ArrayList<>();
        while (iterator.hasNext()) {
            Appointment appointment = iterator.next();
            if (appointment.getDate().isEqual(LocalDate.now())) {
                filteredAppointments.add(appointment);
            }
        }
        return filteredAppointments;
    }
}


