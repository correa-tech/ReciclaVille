package com.ReciclaVille.Lab.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ItemDeclarationCreateDTO {

    @NotNull(message = "O id do material é obrigatório")
    private Long materialId;

    @NotNull(message = "A quantidade é obrigatória.")
    @DecimalMin(value = "0.01", message = "A quantidade deve ser maior que zero.")
    private java.math.BigDecimal quantity;


}
