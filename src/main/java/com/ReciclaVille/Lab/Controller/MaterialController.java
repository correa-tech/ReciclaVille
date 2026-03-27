package com.ReciclaVille.Lab.Controller;


import com.ReciclaVille.Lab.DTO.ClientDTO;
import com.ReciclaVille.Lab.DTO.MaterialDTO;
import com.ReciclaVille.Lab.Exception.ResourceNotFoundException;
import com.ReciclaVille.Lab.Service.MaterialService;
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
@RequestMapping("/api/material")
public class MaterialController {

    @Autowired
    private MaterialService materialService;

    @PostMapping
    public ResponseEntity<MaterialDTO> createMaterial(@RequestBody @Valid MaterialDTO dto){
        MaterialDTO materialDTO = materialService.save(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(materialDTO);

    }

    @GetMapping
    public ResponseEntity<List<MaterialDTO>> listALL (){
        List<MaterialDTO> dto = materialService.consultMaterial();
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MaterialDTO> findById (@PathVariable Long id){
        Optional<MaterialDTO> dto = materialService.findById(id);

        return dto.map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Nenhum materia cadastrado nesse ID"));

    }

    @PatchMapping("/{id}")
    public ResponseEntity<MaterialDTO> upadate (@PathVariable Long id, @RequestBody MaterialDTO materialDTO){
        MaterialDTO dto = materialService.update(id, materialDTO);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id){
        materialService.delete(id);
        return ResponseEntity.noContent().build();
    }




}
