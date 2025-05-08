package com.ReciclaVille.Lab.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class MaterialDTO {

    private Long id;
    private String nome;
    private BigDecimal percentualDeCompensacao;

}
