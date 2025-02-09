package io.github.jpanachida.genai.fortesting.petclinic.application;

import io.github.jpanachida.genai.fortesting.petclinic.model.Appointment;
import io.github.jpanachida.genai.fortesting.petclinic.model.Pet;
import io.github.jpanachida.genai.fortesting.petclinic.model.Vet;
import io.github.jpanachida.genai.fortesting.petclinic.service.PetClinicCenter;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Log4j2
@Component
public class PetClinicSimpleDemo implements CommandLineRunner {

    final PetClinicCenter petClinicCenter;

    @Autowired
    public PetClinicSimpleDemo(PetClinicCenter petClinicCenter) {
        this.petClinicCenter = petClinicCenter;
    }

    @Override
    public void run(String... args) {
        log.info("Creating new demo appointment...");

        var pet = new Pet("Burek");
        var vet = new Vet("Zyrardo");
        var appointment = new Appointment(pet, vet, LocalDate.now(), LocalTime.now());

        petClinicCenter.scheduleAppointment(appointment);

        log.info("Scheduled the newly created appointment: {}.", appointment);
    }
}
