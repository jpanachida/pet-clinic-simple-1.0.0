package io.github.jpanachida.genai.fortesting.petclinic.repository;

import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.Mockito;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;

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

    public List<Appointment> findAll() {
        return Collections.unmodifiableList(appointments);
    }
}
