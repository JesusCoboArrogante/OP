package org.example.onepiece.storage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.models.Marina;
import org.example.onepiece.models.Marine;
import org.example.onepiece.models.Persona;

import org.example.onepiece.models.Pirata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class StorageImpl implements  Storage{
    private final Logger logger = LoggerFactory.getLogger(StorageImpl.class);
    private com.fasterxml.jackson.databind.ObjectMapper ObjectMapper;

    public StorageImpl(){
        logger.info("Inicializando el Storage");
    }

    @Override
    public List<Persona> loadData(String filePath) throws PersonajeException.StorageException {
        if (filePath == null || filePath.isEmpty()){
            logger.error("El path del archivo no puede estar vacio o nulo");
            throw new PersonajeException.StorageException("El path del archivo no puede estar vacio o nulo");
        }


        if (!filePath.endsWith(".csv")){
            logger.error("el archivo no es un CSV: {}", filePath);
            throw new PersonajeException.StorageException("el archivo no es un CSV: {}" + filePath);
        }

        Path myPath = Paths.get(filePath);
        if (!myPath.toFile().exists()) {
            logger.error("El archivo no existe: {}", filePath);
            System.out.println(filePath);
            throw new PersonajeException.StorageException("El archivo no existe," + filePath);
        }
        try (var lines = Files.lines(myPath, StandardCharsets.UTF_8)) {
            List<Persona> personaje = lines.skip(1)
                    .map(line ->{
                        String[] parts = line.split(",",-1);
                        int id = Integer.parseInt(parts[0]);
                        String nombre =  parts[1];
                        boolean fruta = Boolean.parseBoolean(parts[2]);
                        boolean haki = Boolean.parseBoolean(parts[3]);
                        boolean activo = Boolean.parseBoolean(parts[5].trim());
                        boolean vivo = Boolean.parseBoolean(parts[4].trim());
                        LocalDateTime createUp = LocalDateTime.parse(parts[6]);
                        LocalDateTime updateUp = LocalDateTime.parse(parts[7]);
                        Persona.Tipo tipo = Persona.Tipo.valueOf(parts[8].trim().toUpperCase());
                        Long recompensa = Long.parseLong(parts[9].trim());
                        String tripulacion = parts[11];
                                if (tipo == Persona.Tipo.PIRATA) {
                                    return Pirata.builder()
                                            .id(id)
                                            .nombre(nombre)
                                            .fruta(fruta)
                                            .haki(haki)
                                            .activo(activo)
                                            .vivo(vivo)
                                            .createUp(createUp)
                                            .updateUp(updateUp)
                                            .tipo(tipo)
                                            .recompensa(recompensa)
                                            .tripulacion(tripulacion)
                                            .build();
                                }

                                if (tipo == Persona.Tipo.MARINE) {
                                    Marine.Rango rango = Marine.Rango.valueOf(parts[10].trim().toUpperCase());
                                    return Marina.builder()
                                            .id(id)
                                            .nombre(nombre)
                                            .fruta(fruta)
                                            .haki(haki)
                                            .activo(activo)
                                            .vivo(vivo)
                                            .createUp(createUp)
                                            .updateUp(updateUp)
                                            .tipo(tipo)
                                            .recompensa(recompensa)
                                            .rango(rango)
                                            .build();
                                }

                                throw new RuntimeException("Tipo desconocido " + tipo);



                    })
                             .toList();
            return personaje;

        } catch (IOException e) {
            throw new PersonajeException.StorageException("error al leer el archivo: " + e.getMessage());
        }catch (Exception e){
            throw new PersonajeException.StorageException("Error al pasear los datos: " + e.getMessage());
        }


    }

    @Override
    public int saveData(List<Persona> persona, String filePath) throws PersonajeException.StorageException {
        if (filePath == null || filePath.isEmpty()){
            logger.error("el archivo no puede ser nulo o vacio");
            throw  new PersonajeException.StorageException("El archivo no puede ser nulo o vacio " + filePath);
        }

        if (!filePath.endsWith(".json")){
            logger.error("el archivo no es un Json" + filePath);
            throw new PersonajeException.StorageException("el archivo tiene que ser un Json " + filePath);
        }

        var myPath = Path.of(filePath);
        try{
            ObjectMapper mapper = new  ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT);
            mapper.registerModule(new JavaTimeModule());
            mapper.writeValue(Files.newBufferedWriter(myPath, StandardCharsets.UTF_8),persona);
            logger.info("datos guardados correctamente en el archivo{}, con un total de {}", filePath, persona.size());
            return persona.size();
        } catch (IOException e) {
            throw new PersonajeException.StorageException("Error al escribir el archivo " + e.getMessage());
        }

    }
}
