package com.example.Copa.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter@NoArgsConstructor
@AllArgsConstructor


public class Partida {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private LocalDate dataPartida;

    @Positive(message = "Quantidade deve ser maior que zero")
    private Integer quantidade;

    @ManyToOne
    private Selecao selecao;


}
