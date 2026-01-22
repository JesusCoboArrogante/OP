package org.example.onepiece.models;

import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@NoArgsConstructor
public abstract class Pirate extends Persona {
    public String tripulacion;
}
