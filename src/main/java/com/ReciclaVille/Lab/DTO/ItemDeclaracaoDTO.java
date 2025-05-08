package com.ReciclaVille.Lab.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ItemDeclaracaoDTO {

    private Long id;
    private Long materialId;
    private String nomeMaterial;
    private BigDecimal quantidade;
    private BigDecimal valorTotal;

}
