package com.ReciclaVille.Lab.DTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class CreateDTODeclaration {

    @NotNull(message = "O id do cliente é obrigatório")
    private Long clientId;

    @NotNull(message = "A data de início é obrigatória.")
    @PastOrPresent(message = "A data de início não pode ser futura.")
    private LocalDate startDate;

    @NotNull(message = "A data de fim é obrigatória.")
    private LocalDate endDate;

    @NotNull(message = "A lista de itens não pode ser nula.")
    @Size(min = 1, message = "A declaração deve conter ao menos um item.")
    private List<ItemDeclarationCreateDTO> items;

}
