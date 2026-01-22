package org.example.onepiece.models;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@Data
public abstract class Persona {

    public void getRecompensa(int i, int i1) {
    }



    public enum Tipo { PIRATA, MARINE }

    public static final int NEW_PERSONAJE_ID = -1;

    protected int id;
    protected String nombre;
    protected boolean fruta;
    protected boolean haki;
    protected boolean activo;
    protected boolean vivo;
    protected LocalDate createUp;
    protected LocalDate updateUp;
    protected Tipo tipo;
    protected int recompensa;

    public abstract void reclamar();
}
