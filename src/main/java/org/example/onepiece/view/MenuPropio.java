package org.example.onepiece.view;

import lombok.extern.slf4j.Slf4j;
import org.example.onepiece.dao.PersonajeEntity;
import org.example.onepiece.exception.PersonajeException;
import java.io.IOException;
import java.nio.file.Paths;
import org.example.onepiece.dao.PersonajeDao;
import org.example.onepiece.database.JdbiManager;
import org.example.onepiece.models.*;
import org.example.onepiece.repository.PersonaRepository;
import org.example.onepiece.repository.PersonaRepositoryImpl;
import org.example.onepiece.service.Service;
import org.example.onepiece.service.ServiceImpl;
import org.example.onepiece.storage.Storage;
import org.example.onepiece.storage.StorageImpl;

import java.util.List;
import java.util.Scanner;

@Slf4j
public class MenuPropio {

    PersonajeDao dao = JdbiManager.getInstance().getPersonajeDao();
    PersonaRepository repository = new PersonaRepositoryImpl(dao);
    Storage storage = new StorageImpl();
    Service service = new ServiceImpl(repository, storage);

    public MenuPropio() throws IOException {
    }

    public void importar(){
        try{
            var csv = Paths.get("data", "one_piece.csv").toString();
            service.importFromCsv(csv);
        }catch (PersonajeException.StorageException | PersonajeException.ValidationException e){
            System.err.println("Error cargando CSV: " + e.getMessage());
        }
    }


    public void crear() throws PersonajeException.ValidationException, IOException {
        Scanner elecion = new Scanner(System.in);
        System.out.println("Que personaje quieres crear Marine o Pirata");
        System.out.print("1 - Marine 2 - Pirata  ");
        int opcion = elecion.nextInt();

        System.out.println("Nombre del objetivo");
        String name = elecion.next();
        System.out.println("Posee fruta");
        Boolean fruit = elecion.nextBoolean();
        System.out.println("Posee haki");
        Boolean ha = elecion.nextBoolean();
        System.out.println("Esta vivo");
        Boolean live = elecion.nextBoolean();
        System.out.println("Esta en activo");
        Boolean asset = elecion.nextBoolean();

        if (opcion == 1) {
            System.out.println("""
                    Que rango tiene 
                    1 - Almirante de flota
                    2 - Almirante
                    3 - Vicealmirante
                    4 - Oficial""");
            int range = elecion.nextInt();
            Marine.Rango rang = null;
            switch (range){
                case 1:
                    rang = Marine.Rango.ALMIRANTE_DE_LA_FLOTA;
                    break;
                case 2:
                    rang = Marine.Rango.ALMIRANTE;
                    break;
                case 3:
                    rang = Marine.Rango.VICEALMIRANTE;
                    break;

                case 4:
                    rang = Marine.Rango.OFICIAL;
            }



            Persona marine = Marina.builder()
                    .nombre(name)
                    .fruta(fruit)
                    .haki(ha)
                    .activo(live)
                    .vivo(asset)
                    .tipo(Persona.Tipo.MARINE)
                    .recompensa(1L)
                    .rango(rang)
                    .build();

            var creando = service.save(marine);
            System.out.println("creando a " + creando.getNombre());
            System.out.println("Pirata creado con ID: " + creando.getId());
        }else if (opcion == 2){
            System.out.println("Nombre de la tripulacion");
            String crew = elecion.next();

            Persona pirata = Pirata.builder()
                    .nombre(name)
                    .fruta(fruit)
                    .haki(ha)
                    .activo(live)
                    .vivo(asset)
                    .tipo(Persona.Tipo.PIRATA)
                    .recompensa(1L)
                    .tripulacion(crew)
                    .build();
            var creando = service.save(pirata);
            System.out.println("creando a " + creando.getNombre());
            System.out.println("Pirata creado con ID: " + creando.getId());
        }
    }
    public void ver() throws PersonajeException.NotFoundException {
        var lista = service.findAll();
        lista.forEach(System.out::println);
    }

    public void actualizar() throws PersonajeException.NotFoundException, PersonajeException.ValidationException {
        Scanner elecion = new Scanner(System.in);
        System.out.println("Introduce el id del personaje");
        int actua = elecion.nextInt();
        Persona persona = service.findById(actua);
        System.out.println("""
                que quieres cambiar: 
                1 - nombre 
                2 - fruta 
                3 - haki 
                4 - vivo 
                5 - activo 
                6 - recompenda
                7 - tripulacion
                8 - rango""");
        int opcion = elecion.nextInt();
        switch (opcion){
            case 1:
                System.out.println("introduce el nuevo nombre");
                String nombre = elecion.next();
                persona.setNombre(nombre);
                var cambio = service.update(persona);

                break;
            case 2:
                System.out.println("introduce el nuevo fruta");
                Boolean fruta = elecion.nextBoolean();
                persona.setFruta(fruta);
                service.update(persona);
                break;
            case 3:
                System.out.println("introduce el nuevo haki");
                Boolean haki = elecion.nextBoolean();
                persona.setHaki(haki);
                service.update(persona);
                break;

            case 4:
                System.out.println("introduce el nuevo vivo");
                Boolean vivo = elecion.nextBoolean();
                persona.setVivo(vivo);
                service.update(persona);
                break;
            case 5:
                System.out.println("introduce el nuevo activo");
                Boolean activo = elecion.nextBoolean();
                persona.setActivo(activo);
                service.update(persona);
                break;
            case 6:
                System.out.println("introduce el nuevo recompensa");
                Long recompenda = elecion.nextLong();
                persona.setRecompensa(recompenda);
                service.update(persona);
                break;
            case 7:
                if (persona instanceof Pirata pirata){
                    System.out.println("Introduce nueva tripulacion");
                    String tripulacion = elecion.next();
                    pirata.setTripulacion(tripulacion);
                    service.update(pirata);
                }else {
                    System.err.println("No es un pirata");
                }
                break;
            case 8:
                if (persona instanceof Marina marina){
                    System.out.println("Introduce nuevo rango");
                    String rango = elecion.next().toUpperCase();
                    marina.setRango(Marine.Rango.valueOf(rango));
                   service.update(marina);
                }else {
                    System.err.println("No es un marine");
                }
        }


    }
    public void borrar() throws PersonajeException.NotFoundException {
        Scanner elecion = new Scanner(System.in);
        System.out.println("introduce el id que quieres borrar");
        int identificador = elecion.nextInt();
        service.deleterById(identificador);
    }

    public void exportar() throws PersonajeException.StorageException {
       try{
           var json = Paths.get("data", "dataJson.json").toString();
           service.exportToJson(json);
       }catch (PersonajeException.StorageException e){
          System.err.println("Error exportando el Json " + e.getMessage());
       }
    }

    public void buscar() throws PersonajeException.NotFoundException {
        Scanner elecion = new Scanner(System.in);
        System.out.println("introduce el id:");
        int identificador = elecion.nextInt();
        System.out.println(service.findById(identificador));

        System.out.println("introduce el nombre");
        String nombre = elecion.next();
        List<PersonajeEntity> name = dao.findByName(nombre);
        name.forEach(System.out::println);

        Persona personaje = service.findById(identificador);
        personaje.reclamar();
    }

    public void dejar() throws PersonajeException.NotFoundException {
        Scanner eleccion = new Scanner(System.in);
        System.out.println("introdzca el numero de la presa");
        int identificador = eleccion.nextInt();
        Persona busqueda = service.findById(identificador);
        busqueda.reclamar();
    }
}



