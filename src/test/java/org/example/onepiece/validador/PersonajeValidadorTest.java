package org.example.onepiece.validador;

import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.models.Marina;
import org.example.onepiece.models.Marine;
import org.example.onepiece.models.Persona;
import org.example.onepiece.models.Pirata;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
@DisplayName("Test de validacion de Personaje")
class PersonajeValidadorTest {

    private Persona contruirPirata(){
        Persona pirata = Pirata.builder()
                .id(1)
                .nombre("inventado")
                .fruta(false)
                .haki(false)
                .activo(true)
                .vivo(true)
                .createUp(LocalDateTime.now())
                .updateUp(LocalDateTime.now())
                .tipo(Persona.Tipo.PIRATA)
                .recompensa(10000L)
                .tripulacion("false")
                .build();
        return pirata;
    }

    private Persona construirMarine(){
        Persona marina = Marina.builder()
                .nombre("falso")
                .fruta(false)
                .haki(false)
                .activo(true)
                .vivo(false)
                .tipo(Persona.Tipo.PIRATA)
                .createUp(LocalDateTime.now())
                .updateUp(LocalDateTime.now())
                .tipo(Persona.Tipo.MARINE)
                .recompensa(520L)
                .rango(Marine.Rango.OFICIAL)
                .build();
        return  marina;

    }

    @org.junit.jupiter.api.Nested
    @DisplayName("Pirata correcto")
    class PirataPositivo{
        @Test
        @DisplayName("Pirata no lanza excepcion")
        void PirataNoLanceExcepcion(){
            Persona pirata = contruirPirata();
            assertDoesNotThrow(()-> PersonajeValidador.validate(pirata));
        }
    }

    @Nested
    @DisplayName("Marine correcto")
    class MarinePositivo{
        void MarineNoLanceExcepcion(){
            Persona marine = construirMarine();
            assertDoesNotThrow(() -> PersonajeValidador.validate(marine));
        }
    }

    @org.junit.jupiter.api.Nested
    @DisplayName("Pirata negativo")
    class PirataNegativo{
        @Test
        @DisplayName("Pirata")
        void PirataLanzaNull(){
            assertThrows(PersonajeException.ValidationException.class, () -> PersonajeValidador.validate(null));
        }


        @Test
        @DisplayName("Nombre en blanco mal")
        void nombreBLanco(){
            Persona pirta = contruirPirata();
            pirta.setNombre(" ");
            PersonajeException.ValidationException ex = assertThrows(PersonajeException.ValidationException.class,
                    () -> PersonajeValidador.validate(pirta));
            assertTrue(ex.getMessage().contains("nombre"));
        }

        @Test
        @DisplayName("Pirata nombre null")
        void nombreNullExcep(){
            Persona pirata = contruirPirata();
            pirata.setNombre(null);
            PersonajeException.ValidationException ex = assertThrows(PersonajeException.ValidationException.class,
                    () -> PersonajeValidador.validate(pirata));
            assertTrue(ex.getMessage().toLowerCase().contains("nombre"));
        }

        @Test
        @DisplayName("Pirata recompensa negativa")
        void  recompendaNegativa(){
            Persona pirata = contruirPirata();
            pirata.setRecompensa(-1000L);
            PersonajeException.ValidationException ex = assertThrows(PersonajeException.ValidationException.class,
                    () -> PersonajeValidador.validate(pirata));
            assertTrue(ex.getMessage().toLowerCase().contains("recompensa"));
        }

        @Test
        @DisplayName("Si esta activo no debe de estar vivo")
        void estadoVida(){
            Persona pirata = contruirPirata();
            pirata.setVivo(false);
            pirata.setActivo(true);
            PersonajeException.ValidationException ex = assertThrows(PersonajeException.ValidationException.class,
                    () -> PersonajeValidador.validate(pirata));
            assertTrue(ex.getMessage().toLowerCase().contains("activo"));
        }
    }

    @org.junit.jupiter.api.Nested
    @DisplayName("Pirata negativo")
    class MarineNegativo{
        @Test
        @DisplayName("Marine")
        void PirataLanzaNull(){
            assertThrows(PersonajeException.ValidationException.class, () -> PersonajeValidador.validate(null));
        }


        @Test
        @DisplayName("Nombre en blanco mal")
        void nombreBLanco(){
            Persona marine = construirMarine();
            marine.setNombre(" ");
            PersonajeException.ValidationException ex = assertThrows(PersonajeException.ValidationException.class,
                    () -> PersonajeValidador.validate(marine));
            assertTrue(ex.getMessage().contains("nombre"));
        }

        @Test
        @DisplayName("Pirata nombre null")
        void nombreNullExcep(){
            Persona marine = construirMarine();
            marine.setNombre(null);
            PersonajeException.ValidationException ex = assertThrows(PersonajeException.ValidationException.class,
                    () -> PersonajeValidador.validate(marine));
            assertTrue(ex.getMessage().toLowerCase().contains("nombre"));
        }

        @Test
        @DisplayName("Pirata recompensa negativa")
        void  recompendaNegativa(){
            Persona marine = construirMarine();
            marine.setRecompensa(-1000L);
            PersonajeException.ValidationException ex = assertThrows(PersonajeException.ValidationException.class,
                    () -> PersonajeValidador.validate(marine));
            assertTrue(ex.getMessage().toLowerCase().contains("recompensa"));
        }

        @Test
        @DisplayName("Si esta activo no debe de estar vivo")
        void estadoVida(){
            Persona marine = contruirPirata();
            marine.setVivo(false);
            marine.setActivo(true);
            PersonajeException.ValidationException ex = assertThrows(PersonajeException.ValidationException.class,
                    () -> PersonajeValidador.validate(marine));
            assertTrue(ex.getMessage().toLowerCase().contains("activo"));
        }
    }


    @Test
    void validate() {

    }
}