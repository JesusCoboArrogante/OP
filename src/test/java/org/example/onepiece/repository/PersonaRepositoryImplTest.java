package org.example.onepiece.repository;

import javafx.beans.binding.When;
import org.example.onepiece.dao.PersonajeDao;
import org.example.onepiece.dao.PersonajeEntity;
import org.example.onepiece.models.Persona;
import org.example.onepiece.models.Pirata;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("Test del repositorio")
class PersonaRepositoryImplTest {

    @Mock
    PersonajeDao dao;

    @InjectMocks
    PersonaRepository repo;
    private Persona construirPersonajeDominio(){
        return Pirata.builder()
                .id(1)
                .nombre("Monkey D. Luffy")
                .fruta(true)
                .haki(true)
                .activo(true)
                .vivo(true)
                .createUp(LocalDateTime.now())
                .updateUp(LocalDateTime.now())
                .tipo(Persona.Tipo.PIRATA)
                .recompensa(3000000000L)
                .tripulacion("Sombrero de Paja")
                .build();
    }

    private PersonajeEntity construirEntity(int id){
        return PersonajeEntity.builder()
                .id(id)
                .nombre("Monkey D. Luffy")
                .fruta(true)
                .haki(true)
                .activo(true)
                .vivo(true)
                .createUp(LocalDateTime.now())
                .updateUp(LocalDateTime.now())
                .tipo(Persona.Tipo.PIRATA)
                .recompensa(3000000000L)
                .tripulacion("Sombrero de Paja")
                .build();
    }

    @Nested
    @DisplayName("Casos positivos")
    class CasosPositivos{
        @Test
        @DisplayName("findAll lista mapeado correcta")
        void findAllListaMapeada(){
            when(dao.findAll()).thenReturn(List.of(
                    construirEntity(1),
                    construirEntity(2)
            ));
            List<Persona> res = repo.findALL();

            assertAll("Lista mapeada",
                    () -> assertNotNull(res),
                    () -> assertEquals(2, res.size()),
                    () -> assertEquals(1, res.get(0).getId()),
                    () -> assertEquals("Monkey D. Luffy", res.get(0).getNombre()),
                    () -> assertEquals(Persona.Tipo.PIRATA, res.get(0).getTipo())
                    );
            verify(dao).findById(1);
        }
        @Test
        @DisplayName("save delega en el dao y devuelve el personaje con el id generado")
        void saveDelegaDao
                Persona nuevo = construirPersonajeDominio();


    }


}