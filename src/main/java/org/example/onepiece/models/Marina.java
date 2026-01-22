package org.example.onepiece.models;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.example.onepiece.models.Persona;

import java.time.LocalDate;

@Data
@SuperBuilder
@NoArgsConstructor
public class Marina extends Marine {

    public Marina(int id, String nombre, Boolean fruta, Boolean haki, Boolean vivo, Boolean activo, LocalDate createUp, LocalDate updateUp, String tipo, double recompensa, String rango) {
    }

    @Override
    public void reclamar() {
        System.out.println("Envia la cabeza del " + Tipo.MARINE + " " + this.nombre +
                " a la " + Persona.Tipo.PIRATA + " por " + this.recompensa);
    }
}

