package org.example.onepiece.models;

import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@NoArgsConstructor
public abstract class Marine extends Persona {

     public enum Rango {
          ALMIRANTE_DE_LA_FLOTA, ALMIRANTE, VICEALMIRANTE, CONTRAALMIRANTE, COMODORO,
          CAPITAN, COMANDANTE, CAPITAN_DE_CORBETA, TENIENTE, TENIENTE_JUNIOR, ALFEREZ,
          SUBOFICIAL_MAYOR, SARGENTO_MAYOR, SARGENTO, CABO, MARINERO_DE_PRIMERA, MARINERO
     }

     public Rango rango;
}

