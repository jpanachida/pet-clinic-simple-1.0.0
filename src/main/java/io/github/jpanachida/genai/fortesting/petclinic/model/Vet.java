package io.github.jpanachida.genai.fortesting.petclinic.model;

import lombok.Getter;

@Getter
public class Vet {

    private final String name;

    public Vet(String name) {
        this.name = name;
    }
}