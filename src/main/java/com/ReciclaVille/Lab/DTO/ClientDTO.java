package com.ReciclaVille.Lab.DTO;


import lombok.Data;

@Data
public class ClientDTO {

    private Long id;
    private String name;
    private String cnpj;
    private String economicActivity;
    private String responsible;

}
