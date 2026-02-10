package org.example.onepiece.service;

import org.example.onepiece.dao.PersonajeEntity;
import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.models.Persona;

import java.util.List;

public interface Service {
    List<Persona> findAll();
    Persona findById(int id) throws PersonajeException.NotFoundException;
    Persona save (Persona persona) throws PersonajeException.ValidationException;
    Persona update (Persona persona) throws PersonajeException.NotFoundException, PersonajeException.ValidationException;
    boolean deleterById (int id) throws PersonajeException.NotFoundException;
    void importFromCsv (String filePath) throws PersonajeException.StorageException, PersonajeException.ValidationException;
    void exportToJson (String filePath) throws PersonajeException.StorageException;


}
