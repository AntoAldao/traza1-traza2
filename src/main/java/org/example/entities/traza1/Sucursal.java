package org.example.entities.traza1;


import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;


@AllArgsConstructor // para agregar un constructor con todos los atributos
@NoArgsConstructor // para agregar un constructor vacío
@Setter
@Getter
@ToString(exclude = "empresa")  // excluimos la empresa para evitar recursión infinita sino da error de StackOverflow
@SuperBuilder // esto es para usar el patrón builder
public class Sucursal {
    private Long id;
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private boolean esCasaMatriz;

    private Domicilio domicilio;

    private Empresa empresa;
}
