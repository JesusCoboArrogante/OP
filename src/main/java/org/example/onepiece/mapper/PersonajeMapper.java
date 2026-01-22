package org.example.onepiece.mapper;

import org.example.onepiece.dao.PersonajeEntity;
import org.example.onepiece.models.Marina;
import org.example.onepiece.models.Persona;
import org.example.onepiece.models.Pirata;

import java.time.LocalDate;

public class PersonajeMapper {
    private PersonajeMapper(){}

    public static PersonajeEntity toEntity(Persona persona) {
        if (persona == null) return null;

        var builder = PersonajeEntity.builder()
                .id(persona.getId())
                .nombre(persona.getNombre())
                .fruta(persona.isFruta())
                .haki(persona.isHaki())
                .vivo(persona.isVivo())
                .activo(persona.isActivo())
                .createUp(persona.getCreateUp())
                .updateUp(persona.getUpdateUp())
                .tipo(String.valueOf(persona.getTipo()))
                .recompensa(persona.getRecompensa());

        if (persona instanceof Pirata pirata) {
            builder.tripulacion(pirata.tripulacion);
            builder.rango(null);
        }
        else if (persona instanceof Marina marina) {
            builder.tripulacion(null);
            builder.rango(
                    marina.rango.name()
            );
        }

        return builder.build();
    }


    public  static Persona fromEntity(PersonajeEntity entity){
        if (entity == null) return null;
        return new Marina(
                entity.getId(),
                entity.getNombre(),
                entity.getFruta(),
                entity.getHaki(),
                entity.getVivo(),
                entity.getActivo(),
                entity.getCreateUp(),
                entity.getUpdateUp(),
                entity.getTipo(),
                entity.getRecompensa(),
                entity.getRango()
        );

    }


}
