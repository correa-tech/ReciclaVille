package com.ReciclaVille.Lab.DTO;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
public class DeclaracaoDTO {

    private Long id;
    private Long clienteId;
    private String nomeCliente;
    private LocalDate dataDaDeclaracao;
    private LocalDate dataInicial;
    private LocalDate dataFinal;
    private BigDecimal totalDeMateriais;
    private BigDecimal totalDeCompensacao;
    private List<ItemDeclaracaoDTO> itens;

}
