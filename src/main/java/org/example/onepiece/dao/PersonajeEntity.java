package org.example.onepiece.dao;

import lombok.Builder;
import lombok.Data;
import org.example.onepiece.models.Marine;
import org.example.onepiece.models.Persona;
import org.jdbi.v3.core.mapper.reflect.ColumnName;
import org.jdbi.v3.core.mapper.reflect.JdbiConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@Builder
public class PersonajeEntity {
    @Builder.Default
    private int id = Persona.NEW_PERSONAJE_ID;
    private String nombre;
    private Boolean fruta;
    private Boolean haki;
    private Boolean vivo;
    private Boolean activo;
    private LocalDateTime createUp;
    private LocalDateTime updateUp;
    private Persona.Tipo tipo;
    private Long recompensa;
    private String tripulacion;
    private Marine.Rango rango;


    @JdbiConstructor
    public PersonajeEntity(
            @ColumnName("id") int id,
            @ColumnName("nombre") String nombre,
            @ColumnName("fruta") Boolean fruta,
            @ColumnName("haki") Boolean haki,
            @ColumnName("vivo") Boolean vivo,
            @ColumnName("activo") Boolean activo,
            @ColumnName("createUp") LocalDateTime createUp,
            @ColumnName("updateUp") LocalDateTime updateUp,
            @ColumnName("tipo") Persona.Tipo tipo,
            @ColumnName("recompensa") Long recompensa,
            @ColumnName("tripulacion") String tripulacion,
            @ColumnName("rango") Marine.Rango rango
            ){
        this.id = id;
        this.nombre = nombre;
        this.fruta = fruta;
        this.haki = haki;
        this.vivo = vivo;
        this.activo = activo;
        this.createUp = createUp;
        this.updateUp = updateUp;
        this.tipo = tipo;
        this.recompensa = recompensa;
        this.tripulacion = tripulacion;
        this.rango = rango;
    }



}







