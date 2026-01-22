package org.example.onepiece.storage;

import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.models.Persona;

import java.util.List;

public interface Storage {
    List <Persona> loadData(String filePath) throws PersonajeException.StorageException;
    int saveData(List<Persona> persona, String filePath) throws PersonajeException.StorageException;
}
