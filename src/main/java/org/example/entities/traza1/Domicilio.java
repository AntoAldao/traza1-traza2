package org.example.entities.traza1;

import lombok.*;
import lombok.experimental.SuperBuilder;


@AllArgsConstructor // para agregar un constructor con todos los atributos
@NoArgsConstructor // para agregar un constructor vacío
@Setter
@Getter
@ToString(exclude = "localidad")  // excluimos la localidad para evitar recursión infinita sino da error de StackOverflow
@SuperBuilder // esto es para usar el patrón builder
public class Domicilio {
    private Long id;
    private String calle;
    private Integer numero;
    private Integer cp;
    private Integer piso;
    private Integer nroDpto;

    private Localidad localidad;
}

