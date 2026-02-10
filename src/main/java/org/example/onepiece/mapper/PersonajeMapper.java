package org.example.onepiece.mapper;

import org.example.onepiece.dao.PersonajeEntity;
import org.example.onepiece.models.Marina;
import org.example.onepiece.models.Marine;
import org.example.onepiece.models.Persona;
import org.example.onepiece.models.Pirata;

import java.time.LocalDate;
import java.util.Locale;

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
                .tipo(persona.getTipo())
                .recompensa(persona.getRecompensa());

        if (persona instanceof Pirata pirata) {
            builder.tripulacion(pirata.getTripulacion());
            builder.rango(null);
        } else if (persona instanceof Marina marina) {
            builder.tripulacion(null);
            builder.rango(Marine.Rango.valueOf(marina.getRango().name()));
        }
         

        return builder.build();
    }


    public static Persona fromEntity(PersonajeEntity entity) {
        if (entity == null) return null;



        if (entity.getTipo() == Persona.Tipo.PIRATA) {
            return new Pirata(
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
                    entity.getTripulacion()
            );
        } else {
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
}
