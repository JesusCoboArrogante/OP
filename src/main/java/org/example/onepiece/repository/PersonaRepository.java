package org.example.onepiece.repository;

import org.example.onepiece.models.Persona;

import java.util.List;
import java.util.Optional;

public interface PersonaRepository {
    List<Persona> findALL();
    Optional <Persona> findById(int id);
    Persona save (Persona persona);
    Optional<Persona> update(Persona persona);
    boolean deleteById(int id);
}
