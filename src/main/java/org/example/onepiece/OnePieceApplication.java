package org.example.onepiece;

import org.example.onepiece.dao.PersonajeDao;
import org.example.onepiece.database.JdbiManager;
import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.models.*;
import org.example.onepiece.repository.PersonaRepository;
import org.example.onepiece.repository.PersonaRepositoryImpl;
import org.example.onepiece.service.Service;
import org.example.onepiece.service.ServiceImpl;
import org.example.onepiece.storage.Storage;
import org.example.onepiece.storage.StorageImpl;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDate;

@SpringBootApplication
public class OnePieceApplication {

    public static void main(String[] args) throws IOException, PersonajeException.ValidationException, PersonajeException.StorageException {

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Instant start = Instant.now();
        PersonajeDao dao = JdbiManager.getInstance().getPersonajeDao();
        PersonaRepository repository = new PersonaRepositoryImpl(dao);
        Storage storage = new StorageImpl();
        Service service = new ServiceImpl(repository,storage);

        try {
            System.out.println("Cargando datos CSV");
            var csvPath  = Paths.get("data","one_piece.csv").toString();
            service.importFromCsv(csvPath);
            System.out.println("<------------------------------------------------------------------------------>");
            var personajes = service.findAll();
            personajes.forEach(System.out::println);
            System.out.println("<------------------------------------------------------------------------------>");
            
        } catch (PersonajeException.StorageException | PersonajeException.ValidationException e){
            System.err.println("Error cargando CSV: " + e.getMessage());
        }
        System.out.println("Personaje prueba");
        Pirata nuevoPirata = Pirata.builder()
                .nombre("inventado")
                .fruta(true)
                .haki(true)
                .activo(true)
                .vivo(true)
                .createUp(LocalDate.now())
                .updateUp(LocalDate.now())
                .tipo(Persona.Tipo.PIRATA)
                .recompensa(1000)
                .tripulacion("niguna")
                .build();
        try {
            System.out.println("creando a " + nuevoPirata.getNombre());
            var creando = service.save(nuevoPirata);
            System.out.println("Pirata creado con ID: " + creando.getId());
            var mirar = service.findById(51);
            System.out.println("<------------------------------------------------------------------------------>");
            System.out.println("actualizar personaje " + nuevoPirata);
            System.out.println("recompensa antiguo " + creando.getRecompensa());
            creando.setRecompensa(69);
            var actualizar = service.update(creando);
            System.out.println("personaje actualizado: " + actualizar.getRecompensa());
            System.out.println("<------------------------------------------------------------------------------>");
            System.out.println("borrar personaje");
            var borrar = service.deleterById(actualizar.getId());
            System.out.println("borrar: " + borrar);
        }catch (PersonajeException.ValidationException e){
            System.err.println("Error manipulando tenista de prueba: " + e.getMessage());
        } catch (PersonajeException.NotFoundException e) {
            throw new RuntimeException(e);
        }
        System.out.println("<------------------------------------------------------------------------------>");
        try {
            System.out.println("exportando al json");
            var jsonExpor = Paths.get("data","dataJson.json").toString();
            service.exportToJson(jsonExpor);
        }catch (PersonajeException.StorageException e){
            System.err.println("Error exportando Json: " + e.getMessage());
        }
        System.out.println("<------------------------------------------------------------------------------>");
        var persona = service.findAll();
    }
}
