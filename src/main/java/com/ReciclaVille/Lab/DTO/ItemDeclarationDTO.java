package com.ReciclaVille.Lab.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ItemDeclarationDTO {

    private Long id;
    private Long materialId;
    private String nameMaterial;
    private BigDecimal quantity;
    private BigDecimal totalValue;

}
