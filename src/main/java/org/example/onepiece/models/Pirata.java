package org.example.onepiece.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.SuperBuilder;
import org.example.onepiece.dao.PersonajeEntity;

import java.time.LocalDate;


@Data
@SuperBuilder
public class Pirata extends Pirate {


    public Pirata(int id,String nombre, boolean fruta, boolean haki, boolean activo, boolean vivo, LocalDate createUp, LocalDate updateUp, Tipo tipo, int recompensa, String tripulacion) {
        this.id = id;
        this.nombre = nombre;
        this.fruta = fruta;
        this.haki = haki;
        this.activo = activo;
        this.vivo = vivo;
        this.createUp = createUp;
        this.updateUp = updateUp;
        this.tipo = tipo;
        this.recompensa = recompensa;
        this.tripulacion = tripulacion;
    }





    public Pirata(int id, String nombre, Boolean fruta, Boolean haki, Boolean vivo, Boolean activo, LocalDate createUp, LocalDate updateUp, String tipo, int recompensa, String tripulacion) {
        super();
    }


    @Override
    public void reclamar() {
        System.out.println("Envia la cabeza del "+ Tipo.PIRATA + " "+ this.nombre + " a la " + Tipo.MARINE + " por " + this.recompensa);
    }

}
