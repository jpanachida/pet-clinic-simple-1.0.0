package io.github.jpanachida.genai.fortesting.petclinic.model;

import lombok.Getter;

@Getter
public class Pet {

    private final String name;

    public Pet(String name) {
        this.name = name;
    }
}