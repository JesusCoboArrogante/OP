package org.example.onepiece.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.SuperBuilder;
import org.example.onepiece.dao.PersonajeEntity;

import java.time.LocalDate;
import java.time.LocalDateTime;


@SuperBuilder
public class Pirata extends Pirate {


    public Pirata(int id, String nombre, boolean fruta, boolean haki, boolean activo, boolean vivo, LocalDateTime createUp, LocalDateTime updateUp, Tipo tipo, Long recompensa, String tripulacion) {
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
        this.setTripulacion(tripulacion);
    }





    public Pirata(int id, String nombre, Boolean fruta, Boolean haki, Boolean vivo, Boolean activo, LocalDate createUp, LocalDate updateUp, String tipo, int recompensa, String tripulacion) {
        super();
    }


    @Override
    public void reclamar() {
        System.out.println("Envia la cabeza del "+ Tipo.PIRATA + " "+ this.getNombre() + " a la " + Tipo.MARINE + " por " + this.getRecompensa());
    }

}
