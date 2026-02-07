package com.Program.demo.Entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.logging.log4j.message.Message;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Players")
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacio.")
    @Column(nullable = false, unique = true)
    private String nombre;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Raza raza;

    @Min(value = 1, message = "La edad no puede tener 0 o valor negativo.")
    @Column(nullable = false)
    private int edad;

    @Min(value = 1, message = "El poder no puede tener 0 o valor negativo.")
    @Column(nullable = false)
    private long poder;

}
