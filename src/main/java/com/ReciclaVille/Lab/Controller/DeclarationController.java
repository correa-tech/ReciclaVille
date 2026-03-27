package com.ReciclaVille.Lab.Controller;


import com.ReciclaVille.Lab.DTO.CreateDTODeclaration;
import com.ReciclaVille.Lab.DTO.StatementsDTO;
import com.ReciclaVille.Lab.Exception.ResourceNotFoundException;
import com.ReciclaVille.Lab.Model.Statements;
import com.ReciclaVille.Lab.Service.DeclarationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/declaracao")
public class DeclarationController {

    @Autowired
    private DeclarationService declarationService;

    @PostMapping
    public ResponseEntity<StatementsDTO> createDeclaration (@RequestBody @Valid CreateDTODeclaration dtoDeclaration){
        StatementsDTO dto = declarationService.create(dtoDeclaration);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping
    public ResponseEntity<List<StatementsDTO>> listAll (){
        List<StatementsDTO> dto = declarationService.listAllDeclaration();
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StatementsDTO> findById (@PathVariable Long id){
        Optional<StatementsDTO> dto = declarationService.findById(id);

        return dto.map(ResponseEntity::ok)
                .orElseThrow(()-> new ResourceNotFoundException("Id não encontrado"));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id){
        declarationService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
