package com.ReciclaVille.Lab.DTO;


import lombok.Data;

@Data
public class ClienteDTO {

    private Long id;
    private String nome;
    private String cnpj;
    private String atividadeEconomica;
    private String responsavel;

}
