package org.example.onepiece.validador;

import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.models.Persona;


public class PersonajeValidador {

    private PersonajeValidador(){}

    public static void validate (Persona persona ) throws PersonajeException.ValidationException {
        if (persona == null){
            throw new PersonajeException.ValidationException("Pirata o Marine no puede tener el nombre en null");
        }

        if (persona.getNombre() == null  || persona.getNombre().isBlank()){
            throw new PersonajeException.ValidationException("El nombre del Pirata o del Marine no puede ser nulo");
        }

        if (persona.getRecompensa() < 0 ){
            throw new PersonajeException.ValidationException("La recompensa debe ser mayor a 0");
        }

        if (persona.isActivo() && !persona.isVivo()){
                throw  new PersonajeException.ValidationException("El pirata o el Marine si esta en activo debe de estar vivo");
        }


    }
}
