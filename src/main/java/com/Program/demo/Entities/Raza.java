package com.Program.demo.Entities;

public enum Raza {

    SAIYAJIN,
    NAMEKIANO,
    HUMANO,
    MAJIN,
    ANDROIDE,
    DIOS;

    @com.fasterxml.jackson.annotation.JsonCreator
    public static Raza fromString(String value) {
        return Raza.valueOf(value.toUpperCase());
    }
}
