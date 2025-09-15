package com.biblioteca.entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@ToString(exclude = "provincia")

public class Localidad {
    private Integer id;
    private String nombre;
    private Provincia provincia; // 1 Provincia -> n Localidades
}
