package org.example.onepiece.repository;

import org.example.onepiece.dao.PersonajeDao;
import org.example.onepiece.dao.PersonajeEntity;
import org.example.onepiece.mapper.PersonajeMapper;
import org.example.onepiece.models.Persona;
import org.example.onepiece.models.Pirata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class PersonaRepositoryImpl implements PersonaRepository{
    private final Logger logger = (Logger) LoggerFactory.getLogger(PersonaRepositoryImpl.class);
    private final PersonajeDao personajeDao;

    public PersonaRepositoryImpl(PersonajeDao personajeDao) {
        logger.info("Inicializando PersonaRepositoryImp con PersonajeDao");
        this.personajeDao = personajeDao;
    }


    @Override
    public List<Persona> findALL() {
        logger.info("Buscando los personajes");
        return  personajeDao.findAll().stream().map(PersonajeMapper::fromEntity).toList();

    }

    @Override
    public Optional<Persona> findById(int id) {
        logger.info("Buscando el personaje con el id" + id);
        return personajeDao.findById(id).map(PersonajeMapper::fromEntity);
    }

    @Override
    public Persona save(Persona persona) {
        var fecha = LocalDateTime.now();
        persona.setCreateUp(fecha);
        persona.setUpdateUp(fecha);
        PersonajeEntity entityToSave = PersonajeMapper.toEntity(persona);
        entityToSave.setId(Persona.NEW_PERSONAJE_ID);
        logger.info("guardar personaje: " + entityToSave);
        int newId = personajeDao.save(entityToSave);
        persona.setId(newId);
        return persona;
    }


    @Override
    public Optional<Persona> update(Persona persona) {
        logger.info("Actualizando personaje con el id:" + persona.getId());
        var fecha = LocalDateTime.now();
        persona.setUpdateUp(fecha);
        PersonajeEntity entityToUpdate = PersonajeMapper.toEntity(persona);

        int updateRows = personajeDao.update(entityToUpdate);
        return updateRows > 0 ? Optional.of(persona) : Optional.empty();
    }

    @Override
    public boolean deleteById(int id) {
        logger.info("Borrado de personaje con el id " + id );
        return personajeDao.delete(id)>0;
    }
}
