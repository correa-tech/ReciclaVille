package com.ReciclaVille.Lab.DTO;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class DeclaracaoCreateDTO {

    private Long clienteId;
    private LocalDate dataDaDeclaracao;
    private LocalDate dataInicial;
    private LocalDate dataFinal;
    private List<ItemDeclaracaoCreateDTO> itens;

}
