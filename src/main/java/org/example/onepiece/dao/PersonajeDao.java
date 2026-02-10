package org.example.onepiece.dao;

import org.jdbi.v3.sqlobject.config.RegisterConstructorMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import java.util.List;
import java.util.Optional;

@RegisterConstructorMapper(PersonajeEntity.class)
public interface PersonajeDao{
    @SqlQuery("SELECT * FROM persona;")
    List<PersonajeEntity> findAll();

    @SqlQuery("SELECT * FROM persona LIMIT :limit OFFSET :offset;")
    List<PersonajeEntity> findAll(@Bind("limit") int limit, @Bind("offset") int offset);

    @SqlQuery("SELECT * FROM persona WHERE id = :id;")
    Optional<PersonajeEntity> findById(@Bind("id")int id);

    @SqlUpdate(""" 
            INSERT INTO persona(nombre, fruta, haki, vivo, activo, createUp, updateUp, tipo, recompensa, tripulacion, rango)  
            VALUES (:nombre, :fruta, :haki, :vivo, :activo, :createUp, :updateUp, :tipo, :recompensa, :tripulacion, :rango);
            """)
    @GetGeneratedKeys
    int save(@BindBean PersonajeEntity personaje);

    @SqlUpdate ("UPDATE persona SET nombre = :nombre, fruta = :fruta, haki = :haki, vivo = :vivo, activo = :activo, tipo = :tipo, recompensa = :recompensa, tripulacion = :tripulacion, rango = :rango WHERE id = :id;")
    int update(@BindBean PersonajeEntity personaje);

    @SqlUpdate ("DELETE FROM persona WHERE id = :id")
    int delete(@Bind("id") int id);

    @SqlQuery("SELECT * FROM persona WHERE LOWER(nombre) LIKE LOWER (:nombre);")
    List<PersonajeEntity> findByName(@Bind("nombre")String nombre);

    @SqlQuery("SELECT MAX(recompensa) FROM persona")
    long maxPunto();

    @SqlQuery("SELECT MIN (recompensa) FROM persona")
    long minPunto();
}
