package com.sirio.lab.model;

public class animal {
    protected String nombre;

    public animal(String nombre) {
        this.nombre = nombre;
    }

    public void hacerSonido() {
        System.out.println("El animal hace un sonido");
    }
}

