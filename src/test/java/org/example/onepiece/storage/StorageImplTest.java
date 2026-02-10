package org.example.onepiece.storage;

import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.models.Marina;
import org.example.onepiece.models.Persona;
import org.example.onepiece.models.Pirata;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.boot.autoconfigure.couchbase.CouchbaseProperties;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Test de almacenamiento")
class StorageImplTest {
    @TempDir
    Path tempDir;

    private StorageImpl createStorage(){
        return  new StorageImpl();
    }

    private  String crearCsv(String archivo, List<String> lineas) throws IOException{
        Path file = tempDir.resolve(archivo);
        Files.write(file, lineas, StandardCharsets.UTF_8);
        return file.toString();
    }

    private List<String> cabeceraCsv(){
        return List.of("id,nombre,fruta,haki,vivo,activo,createUp,updateUp,tipo,recompensa,rango,tripulacion");
    }

    private  List<Persona> construirEjemplo(){
        return (List<Persona>) List.of(
                Pirata.builder().id(1).nombre("Monkey D. Luffy").fruta(true).haki(true).activo(true).vivo(true).createUp(LocalDateTime.now()).updateUp(LocalDateTime.now()).tipo(Persona.Tipo.PIRATA).recompensa(3000L).build(),
                Marina.builder().id(2).nombre("Garp").fruta(false).haki(true).activo(true).vivo(true).createUp(LocalDateTime.now()).updateUp(LocalDateTime.now()).tipo(Persona.Tipo.MARINE).recompensa(0L).build()
        );
    }

    @Nested
    @DisplayName("Casos positivos")
    class CasosPositivos{
        @Test
        @DisplayName("cargar csv")
        void cargarCsvValidos() throws  Exception{
            StorageImpl storage = createStorage();
            String ruta = Path.of("data", "one_piece.csv").toString();
            List<Persona> persona = storage.loadData(ruta);
            Persona primero = persona.get(0);
            assertAll("cargar Csv y primer registro",
                    () -> assertNotNull(persona),
                    () -> assertTrue(persona.size() >0),
                    () -> assertEquals(1, primero.getId()),
                    () -> assertEquals("Monkey D. Luffy", primero.getNombre()),
                    () -> assertEquals(true, primero.isFruta()),
                    () -> assertEquals(true, primero.isHaki() ),
                    () -> assertEquals(true, primero.isActivo()),
                    () -> assertEquals(true, primero.isVivo()),
                    () -> assertEquals(Persona.Tipo.PIRATA, primero.getTipo()),
                    () -> assertEquals(3000000000L, primero.getRecompensa())
                    );

        }
    }
    @Test
    @DisplayName("Guardar Json")
    void guardarJsonValido() throws Exception{
        StorageImpl storage = createStorage();
        List<Persona> datos = construirEjemplo();
        Path destino = tempDir.resolve("personaje.json");
        int escritorio = storage.saveData(datos, destino.toString());
        String contenido = Files.readString(destino, StandardCharsets.UTF_8);
        assertAll("Guardar Json",
                () -> assertEquals(datos.size(),escritorio),
                () -> assertTrue(Files.exists(destino)),
                () -> assertTrue(contenido.contains("\"nombre\"")),
                () -> assertTrue(contenido.contains("Monkey D. Luffy")),
                () -> assertTrue(contenido.contains("vivo"))
                );
    }

    @Nested
    @DisplayName("casos negativos")
    class CasosNegativos{
        @Test
        @DisplayName("cargar path null lanza una excepcion")
        void  cargarPathNulos(){
            StorageImpl storage = createStorage();
            assertThrows(PersonajeException.StorageException.class, () -> storage.loadData(null));
        }

        @Test
        @DisplayName("cargar path pero vacio")
        void cargarVcio(){
            StorageImpl storage = createStorage();
            assertThrows(PersonajeException.StorageException.class,() -> storage.loadData(""));
        }

        @Test
        @DisplayName("cargar archivo sin extension")
        void sinExtension(){
            StorageImpl storage = createStorage();
            assertThrows(PersonajeException.StorageException.class, () -> storage.loadData(tempDir.resolve("archivo.txt").toString()));
        }

        @Test
        @DisplayName("fichero inexistente")
        void ficheroInexistente(){
            StorageImpl storage = createStorage();
            String ruta = tempDir.resolve("no-existe.csv").toString();
            assertThrows(PersonajeException.StorageException.class, () -> storage.loadData(ruta));
        }

        @Test
        @DisplayName("csv formato invalido")
        void formatoInvalido() throws Exception {
            StorageImpl storage = createStorage();
            String lineaMala = "Monkey D. Luffy,true,true,true,true,3000L";
            String ruta = crearCsv("mal.csv", List.of(
                    cabeceraCsv().get(0),
                    lineaMala
            ));
            assertThrows(PersonajeException.StorageException.class, () -> storage.loadData(ruta));
        }

        @Test
        @DisplayName("cargar csv que produce IOException lanza excepcion")
        void LanzarExcepcion() throws Exception{
            StorageImpl storage = createStorage();
            Path dirComoCsv = tempDir.resolve("directorio.csv");
            Files.createDirectory(dirComoCsv);

            PersonajeException.StorageException ex = assertThrows(PersonajeException.StorageException.class,() -> storage.loadData(dirComoCsv.toString()));
            assertAll("Excepcion de IO al cargar",
                    () -> assertNotNull(ex),
                    () -> assertTrue(ex.getMessage().toLowerCase().contains("archivo"))
            );
        }

        @Test
        @DisplayName("guardar archivo nulo")
        void guardarArchivoNulo(){
            StorageImpl storage = createStorage();
            assertThrows(PersonajeException.StorageException.class, () -> storage.saveData(List.of(), null));
        }

        @Test
        @DisplayName("guardar archivo vacio")
        void guardarArchivoVacio(){
            StorageImpl storage = createStorage();
            assertThrows(PersonajeException.StorageException.class, () -> storage.saveData(List.of(), " "));
        }

        @Test
        @DisplayName("guardar extendion no json")
        void noJson(){
            StorageImpl storage = createStorage();
            assertThrows(PersonajeException.StorageException.class, () -> storage.saveData(List.of(), tempDir.resolve("archivo.txt").toString()));
        }

        @Test
        @DisplayName("guardar en directorio inexistenten")
        void directorioInexistente(){
            StorageImpl storage = createStorage();
            Path subir = tempDir.resolve("no-existe");
            Path destino = subir.resolve("personaje.json");
            assertThrows(PersonajeException.StorageException.class, ()-> storage.saveData(List.of(), destino.toString()));
        }


    }
}




