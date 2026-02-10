package org.example.onepiece.service;

import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.models.Persona;
import org.example.onepiece.models.Pirata;
import org.example.onepiece.repository.PersonaRepository;
import org.example.onepiece.storage.StorageImpl;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.WeakHashMap;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Test de servicio del repositorio")
class ServiceImplTest {
    @Mock
    PersonaRepository repository;

    @Mock
    StorageImpl storage;

    @InjectMocks
    ServiceImpl service;

    private Persona construirPersonajeValido(int id){
        return Pirata.builder()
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

    private Persona conatruirPersonajeInvalido(){
        return Pirata.builder()
                .id(10)
                .nombre("Monkey D. Luffy")
                .fruta(true)
                .haki(true)
                .activo(true)
                .vivo(false)
                .createUp(LocalDateTime.now())
                .updateUp(LocalDateTime.now())
                .tipo(Persona.Tipo.PIRATA)
                .recompensa(-3000000000L)
                .tripulacion("Sombrero de Paja")
                .build();
    }

    @Nested
    @DisplayName("casos Positivos")
    class  CasosPositivos{
       @Test
       @DisplayName("findAll lista del repositorio")
        void findAllListaRepositorio(){
           List<Persona> lista = List.of(construirPersonajeValido(1),construirPersonajeValido(2));
           when(repository.findALL()).thenReturn(lista);
           List<Persona> res = service.findAll();
           assertAll("Lista de servicio",
                   () -> assertNotNull(res),
                   () -> assertEquals(2, res.size()),
                   () -> assertEquals(1, res.get(0).getId()),
                   () -> assertEquals("Monkey D. Luffy", res.get(0).getNombre())
                   );
           verify(repository, times(1)).findALL();

       }

       @Test
       @DisplayName("findALL devukve de ka kusta del repositorio")
       void findALLRepositorio(){
           List<Persona> lista = List.of(construirPersonajeValido(1),construirPersonajeValido(2));
           when(repository.findALL()).thenReturn(lista);
           List<Persona> res = service.findAll();
           assertAll("Lista del servicio",
                   () -> assertNotNull(res),
                   () -> assertEquals(2, res.size()),
                   () -> assertEquals(1, res.get(0).getId()),
                   () -> assertEquals("Monkey D. Luffy", res.get(0).getNombre())
           );
           verify(repository, times(1)).findALL();
       }
       @Test
       @DisplayName("findByIdCache")
       void findByCache() throws Exception{
           Persona persona = construirPersonajeValido(5);
           when(repository.findById(5)).thenReturn(Optional.of(persona));

           Persona primero = service.findById(5);
           Persona segundo = service.findById(5);

           assertAll("cache finById",
                   () -> assertNotNull(primero),
                   () -> assertNotNull(segundo),
                   () -> assertSame(primero, segundo),
                   () -> assertEquals(5, segundo.getId())
                   );
           verify(repository, times(1)).findById(5);

       }

       @Test
        @DisplayName("guardar personaje  valido y mandarla a la cache")
        void guardarCache() throws Exception{
           Persona nuevo = construirPersonajeValido(Persona.NEW_PERSONAJE_ID);
           Persona guardado = construirPersonajeValido(100);
           when(repository.save(any(Persona.class))).thenReturn(guardado);
           Persona res = service.save(nuevo);
           assertAll("guardado",
                   () -> assertNotNull(res),
                   () -> assertEquals(100, res.getId()),
                   () -> assertEquals(nuevo.getNombre(), res.getNombre())
                   );
           reset (repository);
           Persona desdeCache = service.findById(100);
           assertAll("cache tras el guardar",
                   () -> assertNotNull(desdeCache),
                   () -> assertEquals(100,desdeCache.getId())
                   );
           verify(repository, never()).findById(anyInt());
       }
       @Test
        @DisplayName("update existente actualizar y refrescar la cache")
        void updateExistenteActualizaYRefresca()throws Exception{
           Persona original = construirPersonajeValido(7);
           when(repository.findById(7)).thenReturn(Optional.of(original));
           Persona fromRepo = service.findById(7);
           assertNotNull(fromRepo);
           verify(repository, times(1)).findById(7);

           Persona actualizado = construirPersonajeValido(7);
           actualizado.setRecompensa(10L);
           when(repository.update(any(Persona.class))).thenReturn(Optional.of(actualizado));

           Persona res = service.update(actualizado);
           assertAll("actualizado",
                   () -> assertNotNull(res),
                   () -> assertEquals(10L, res.getRecompensa())
                   );
           reset(repository);
           Persona desdeCache = service.findById(7);
           assertAll("cache tras update",
                   () -> assertNotNull(desdeCache),
                   () -> assertEquals(7, desdeCache.getId())
                   );
           verify(repository, never()).findById(7);
       }

       @Test
        @DisplayName("deleterById existoso devuelve un true")
        void deleterByIdCsvCargar() throws  Exception{
           when(repository.deleteById(3)).thenReturn(true);
           boolean ok = service.deleterById(3);
           assertTrue(ok);
           verify(repository).deleteById(3);
       }
       @Test
        @DisplayName("csv completo")
        void csvCompleto() throws Exception{
           List <Persona> lista = List.of(construirPersonajeValido(1),construirPersonajeValido(2));
           when(storage.loadData("ruta.csv")).thenReturn(lista);
           when(repository.save(any(Persona.class))).thenAnswer(inv -> inv.getArgument(0));
           service.importFromCsv("ruta.csv");

           verify(storage, times(1)).loadData("ruta.csv");
           verify(repository, times(2)).save(any(Persona.class));
       }
       @Test
        @DisplayName("exportar json obtener todos  y delega en storage")
        void exportToJson()throws Exception{
           List <Persona> lista = List.of(construirPersonajeValido(1), construirPersonajeValido(2));
           when(repository.findALL()).thenReturn(lista);
           when(storage.saveData(eq(lista), eq("salida.json"))).thenReturn(lista.size());
           service.exportToJson("salida.json");
           verify(repository).findALL();
           verify(storage).saveData(lista,"salida.json");

       }

    }

    @Nested
    @DisplayName("casos negativos")
    class CasosNegativo{
        @Test
        @DisplayName("findById inexistente")
        void findByIdInexistente(){
            when(repository.findById(99)).thenReturn(Optional.empty());
            assertThrows(PersonajeException.NotFoundException.class, () -> service.findById(99));
        }

        @Test
        @DisplayName("guardar los personajes invalidos y lanzar una excepcion")
        void lanzarPersonajeInvalido(){
            Persona invalido = conatruirPersonajeInvalido();
            assertThrows(PersonajeException.ValidationException.class, () -> service.save(invalido));
            verify(repository, never()).save(any());
        }

        @Test
        @DisplayName("update con persona invalido lanza Excepcion")
        void updateInvalido(){
            Persona invalido = conatruirPersonajeInvalido();
            assertThrows(PersonajeException.ValidationException.class, () -> service.update(invalido));
            verify(repository, never()).update(any());
        }

        @Test
        @DisplayName("update inexistente lanzar Excepcion")
        void updateInexistente(){
            Persona persona = construirPersonajeValido(50);
            when(repository.update(any(Persona.class))).thenReturn(Optional.empty());
            assertThrows(PersonajeException.NotFoundException.class, ()-> service.update(persona));
        }

        @Test
        @DisplayName("deleterById que no borrar lanzar una Excepcion")
        void deleterByIdQueNoBorra(){
            when(repository.deleteById(7)).thenReturn(false);
            assertThrows(PersonajeException.NotFoundException.class, () -> service.deleterById(7));
        }

        @Test
        @DisplayName("importar CSV con personaje invalido")
        void ImportCsvInvalido() throws PersonajeException.StorageException {
            List<Persona> lista = List.of(conatruirPersonajeInvalido());
            when(storage.loadData("datos.csv")).thenReturn(lista);

            assertThrows(PersonajeException.ValidationException.class, () -> service.importFromCsv("datos.csv"));
            verify(repository, never()).save(any());
        }

        @Test
        @DisplayName("exportar json cuando storage falla")
        void exportJson() throws PersonajeException.StorageException {
            List<Persona> lista = List.of(construirPersonajeValido(1));
            when(repository.findALL()).thenReturn(lista);
            when(storage.saveData(eq(lista), eq("salida.json"))).thenThrow(new PersonajeException.StorageException("error"));

            assertThrows(PersonajeException.StorageException.class, () -> service.exportToJson("salida.json"));
        }


    }

}