package com.ReciclaVille.Lab.DTO;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class CreateDTODeclaration {

    private Long clientId;
    private LocalDate startDate;
    private LocalDate endDate;
    private List<ItemDeclarationCreateDTO> items;

}
