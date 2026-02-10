package org.example.onepiece.service;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.example.onepiece.config.Config;
import org.example.onepiece.exception.PersonajeException;
import org.example.onepiece.models.Persona;
import org.example.onepiece.repository.PersonaRepository;
import org.example.onepiece.storage.Storage;
import org.example.onepiece.validador.PersonajeValidador;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class ServiceImpl implements Service {
    private final Logger logger = LoggerFactory.getLogger(ServiceImpl.class);
    private final PersonaRepository repository;
    private final Cache<Integer, Persona> personaCache;
    private final Storage storage;

    public ServiceImpl(PersonaRepository repository, Storage storage) throws IOException {
        this.repository = repository;
        this.storage = storage;
        this.personaCache = Caffeine.newBuilder()
                .expireAfterWrite(10, TimeUnit.MINUTES)
                .maximumSize(Config.getInstance().getCacheSize())
                .build();
    }



    @Override
    public List<Persona> findAll() {
        logger.info("Buscando personaje en el servicio");
        return repository.findALL();
    }

    @Override
    public Persona findById(int id) throws PersonajeException.NotFoundException {
        logger.info("Buscando el id {} en la cache ",id);
        Persona cached = personaCache.getIfPresent(id);
        if (cached != null){
            logger.info("Personaje con el id {} encontrado en la cache", id);
            return cached;
        }
        Persona persona = repository.findById(id)
                .orElseThrow(() ->{
                    logger.error("Personaje con el id {} no encontrado", id);
                    return new PersonajeException.NotFoundException("Personaje con el id" + id + "no encontrado");

                });
        personaCache.put(persona.getId(), persona);
        return persona;
    }

    @Override
    public Persona save(Persona persona) throws PersonajeException.ValidationException {
        logger.info("Guardando personaje en el servicio");
        PersonajeValidador.validate(persona);
        Persona saved = repository.save(persona);
        personaCache.put(saved.getId(),saved);
        return saved;
    }

    @Override
    public Persona update(Persona persona) throws PersonajeException.NotFoundException, PersonajeException.ValidationException {
        logger.info("Actualizando personaje con el id {} en el servicio", persona.getId());
        PersonajeValidador.validate(persona);
        Persona updated = repository.update(persona)
                .orElseThrow(() -> {
                    logger.error("Personaje con el id {} no encontrado para actualizado", persona.getId());
                    return new PersonajeException.NotFoundException("Personaje con el id " + persona.getId() + "no encontrado para actualizar");
                });
        personaCache.put(updated.getId(), updated);
            return updated;
                }


    @Override
    public boolean deleterById(int id) throws PersonajeException.NotFoundException {
        logger.info("Borrando personaje con id: {} en el servicio", id);
        personaCache.invalidate(id);
        boolean deleted = repository.deleteById(id);
        if (!deleted){
            logger.error("Personaje con el id {} no encontrado", id);
            throw new PersonajeException.NotFoundException("Personaje con id" + id + "no encontrado para borrar." );
        }
        return true;
    }

    @Override
    public void importFromCsv(String filePath) throws PersonajeException.StorageException, PersonajeException.ValidationException {
        logger.info("Cargando datos desde archivo: {}", filePath);
        List<Persona> personas = storage.loadData(filePath);

        for (Persona persona : personas){
            try{
                PersonajeValidador.validate(persona);
                repository.save(persona);
            }catch (PersonajeException.ValidationException e){
                logger.error("Error de validacion para el personaje{}:{}", persona, e.getMessage());
                throw e;
            }
        }
        logger.info("Datos cargados y guardados en el repositorio desde el archivo: {}. Total: {}", filePath, personas.size());
    }

    @Override
    public void exportToJson(String filePath) throws PersonajeException.StorageException {
        List<Persona> persona = repository.findALL();
        int savedCount = storage.saveData(persona, filePath);
        logger.info("Datos guardado desde el repositorio en el archivo: {} con {} personaje", filePath, savedCount);
    }
}
