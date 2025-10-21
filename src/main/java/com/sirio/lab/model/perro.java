package com.sirio.lab.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Table(name = "RazasDePerros")
@Entity
@Data
@EqualsAndHashCode(callSuper=false)
public class perro extends animal implements Mascota {

    @Id
    private String id;

    @Column
    private String nombre;

    private String años;

    private String tipoDeRaza;

    private String tipoDeColor;

    public perro(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: Guau Guau");
    }

    @Override
    public void jugar() {
        System.out.println(nombre + " está jugando con una pelota");
    }
}

