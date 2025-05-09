package com.ReciclaVille.Lab.DTO;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class StatementsDTO {

    private Long id;
    private Long clientId;
    private String nameClient;
    private LocalDate declarationDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalOfMaterials;
    private BigDecimal totalCompensation;
    private List<ItemDeclarationDTO> items;

}
