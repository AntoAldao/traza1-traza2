package org.example.entities.traza1;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@ToString(exclude = "provincia")  // Excluir provincia para evitar recursión infinita
@SuperBuilder
public class Localidad {
    private Long id;
    private String nombre;
    private Provincia provincia;


}
