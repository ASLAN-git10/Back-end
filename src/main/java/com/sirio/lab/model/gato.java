package com.sirio.lab.model;

public class gato extends animal implements Mascota {
    public gato(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: Miau Miau");
    }

    @Override
    public void jugar() {
        System.out.println(nombre + " está jugando con una caja");
    }
}

