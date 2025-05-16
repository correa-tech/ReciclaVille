package com.ReciclaVille.Lab.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class MaterialDTO {

    private Long id;

    @NotBlank(message = "O nome do material deve ser obrigatório")
    private String name;

    @DecimalMin(value = "0.01", message = "A quantidade deve ser maior que zero.")
    private BigDecimal CompensationPercentage;

}
