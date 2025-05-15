package com.ReciclaVille.Lab.Controller;


import com.ReciclaVille.Lab.DTO.CreateDTODeclaration;
import com.ReciclaVille.Lab.DTO.StatementsDTO;
import com.ReciclaVille.Lab.Model.Statements;
import com.ReciclaVille.Lab.Service.DeclarationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/declaracao")
public class DeclarationController {

    @Autowired
    private DeclarationService declarationService;

    @PostMapping
    public ResponseEntity<StatementsDTO> createDeclaration (@RequestBody @Validated CreateDTODeclaration dtoDeclaration){
        StatementsDTO dto = declarationService.create(dtoDeclaration);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping
    public ResponseEntity<List<StatementsDTO>> listAll (){
        List<StatementsDTO> dto = declarationService.listAllDeclaration();
        return ResponseEntity.ok(dto);
    }


}
