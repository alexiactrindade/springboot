package com.alexia.restaurante.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity(name = "pratos") // permite que a classe seja salva no banco de dados
@Data // importa já os getters, setters, eqquals hash code
@AllArgsConstructor // construtor com todos os atributos
@NoArgsConstructor // Construtor vazio

public class Prato {
    @Id // identifica o ID do banco de dados
    @GeneratedValue(strategy = GenerationType.IDENTITY) // estratégia de criação de ID com autoincremento
    private Long id; // para trabalho com BD relacionais


    @Column(nullable = false, length = 100)
    @NotBlank(message = "O nome é obrigatório!") // Não aceita inserir dados vazios ou brancos
    private String nome;

    @Column(length = 255)
    private String descricao;

    @Column(nullable = false, length = 50)
    @NotBlank(message = "Categoria é obrigatória!")
    private String categoria;


    @Column(nullable = false)
    @Positive(message = "O preço deve ser maior que zero")
    @NotNull(message = "O preço é obrigatório!")
    private BigDecimal preco;

    @Column(nullable = false)
    @NotNull(message = "O campo disponível é obrigatório!")
    private boolean pratoDisponivel = true;


}
