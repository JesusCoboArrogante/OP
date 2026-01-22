package org.example.onepiece.dao;

import lombok.Builder;
import lombok.Data;
import org.example.onepiece.models.Persona;
import org.jdbi.v3.core.mapper.reflect.ColumnName;
import org.jdbi.v3.core.mapper.reflect.JdbiConstructor;

import java.time.LocalDate;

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
    private LocalDate createUp;
    private LocalDate updateUp;
    private String tipo;
    private double recompensa;
    private String tripulacion;
    private String rango;


    @JdbiConstructor
    public PersonajeEntity(
            @ColumnName("id") int id,
            @ColumnName("nombre") String nombre,
            @ColumnName("fruta") Boolean fruta,
            @ColumnName("haki") Boolean haki,
            @ColumnName("vivo") Boolean vivo,
            @ColumnName("activo") Boolean activo,
            @ColumnName("createUp") LocalDate createUp,
            @ColumnName("updateUp") LocalDate updateUp,
            @ColumnName("tipo") String tipo,
            @ColumnName("recompensa") double recompensa,
            @ColumnName("tripulacion") String tripulacion,
            @ColumnName("rango") String rango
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







