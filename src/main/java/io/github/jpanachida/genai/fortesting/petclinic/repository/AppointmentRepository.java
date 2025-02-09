package io.github.jpanachida.genai.fortesting.petclinic.repository;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

@Component
public class AppointmentRepository {
    private final List<Appointment> appointments = new LinkedList<>();

    public void save(Appointment appointment) {
        appointments.add(appointment);
    }

    public Iterable<Appointment> findAll() {
        return Collections.unmodifiableList(appointments);
    }
}
