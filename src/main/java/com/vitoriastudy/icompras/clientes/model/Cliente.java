package com.vitoriastudy.icompras.clientes.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name= "clientes")
@Data
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codigo;
    @Column(name = "nome", nullable = false, length = 150)
    private String nome;
    @Column(name = "cpf", nullable = false, length = 11)
    private String cpf;
    private String logradouro;
    private String numero;
    private String bairro;
    private String email;
    private String telefone;
}
