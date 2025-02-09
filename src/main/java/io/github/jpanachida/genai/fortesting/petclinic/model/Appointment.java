package io.github.jpanachida.genai.fortesting.petclinic.model;

import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
public class Appointment {

    private final Pet pet;

    private final Vet vet;

    private final LocalDate date;

    private final LocalTime time;

    public Appointment(Pet pet, Vet vet, LocalDate date, LocalTime time) {
        this.pet = pet;
        this.vet = vet;
        this.date = date;
        this.time = time;
    }

}
