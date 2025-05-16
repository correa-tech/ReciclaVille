package com.ReciclaVille.Lab.DTO;


import lombok.Data;
import jakarta.validation.constraints.*;
import lombok.NonNull;

@Data
public class ClientDTO {

    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    private String name;

    @NotNull (message = "O cnpj não pode ser nullo")
    @Pattern(regexp = "\\d{14}", message = "O CNPJ deve conter 14 dígitos numéricos.")
    private String cnpj;

    @NotBlank(message = "Atividade Econômica não pode ser nulla")
    private String economicActivity;
    @NotBlank(message = "Responsável não pode ser null")
    private String responsible;
}
