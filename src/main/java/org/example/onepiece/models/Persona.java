package org.example.onepiece.models;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Data

public abstract class Persona {



    public enum Tipo { PIRATA, MARINE }

    public static final int NEW_PERSONAJE_ID = -1;

    private int id;
    private String nombre;
    private boolean fruta;
    private boolean haki;
    private boolean activo;
    private boolean vivo;
    private LocalDateTime createUp;
    private LocalDateTime updateUp;
    private Tipo tipo;
    private Long recompensa;

    public abstract void reclamar();
}
