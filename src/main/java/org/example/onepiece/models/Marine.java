package org.example.onepiece.models;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@ToString(callSuper = true)
public abstract class Marine extends Persona {

     public enum Rango {
          ALMIRANTE_DE_LA_FLOTA, ALMIRANTE, VICEALMIRANTE, OFICIAL;
     }

     private Rango rango;
}

