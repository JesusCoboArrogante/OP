package org.example.onepiece.models;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString(callSuper = true)
public abstract class Pirate extends Persona {
    private String tripulacion;
}
