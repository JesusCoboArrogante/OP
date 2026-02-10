package org.example.onepiece.models;


import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.example.onepiece.models.Persona;

import java.time.LocalDate;
import java.time.LocalDateTime;


@SuperBuilder
@NoArgsConstructor
public class Marina extends Marine {

    public Marina(int id, String nombre, Boolean fruta, Boolean haki, Boolean vivo, Boolean activo, LocalDateTime createUp, LocalDateTime updateUp, Tipo tipo, Long recompensa, Rango rango) {

        this.setId(id);
        this.setNombre(nombre);
        this.setFruta(fruta);
        this.setHaki(haki);
        this.setActivo(activo);
        this.setVivo(vivo);
        this.setCreateUp(createUp);
        this.setUpdateUp(updateUp);
        this.setTipo(tipo);
        this.setRecompensa(recompensa);
        this.setRango(rango);
    }

    @Override
    public void reclamar() {
        System.out.println("Envia la cabeza del " + Tipo.MARINE + " " + this.getNombre() +
                " a la " + Persona.Tipo.PIRATA + " por " + this.getRecompensa());
    }
}

