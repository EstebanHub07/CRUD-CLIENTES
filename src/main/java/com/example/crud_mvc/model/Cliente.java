package com.example.crud_mvc.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "cliente")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Ingrese el nombre del cliente: ")
    private String nombre;
    @NotBlank
    private String telefono;
    @NotBlank(message = "Ingrese la dirrecion: ")
    private String dirreccion;
}