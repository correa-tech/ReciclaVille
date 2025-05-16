package com.ReciclaVille.Lab.Controller;


import com.ReciclaVille.Lab.DTO.ClientDTO;
import com.ReciclaVille.Lab.Exception.ResourceNotFoundException;
import com.ReciclaVille.Lab.Model.Client;
import com.ReciclaVille.Lab.Repository.ClientRepository;
import com.ReciclaVille.Lab.Service.ClientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/api/client")
public class ClientController {


    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientDTO> createClient (@RequestBody @Valid ClientDTO ClientDTO) throws Exception {
        ClientDTO dto = clientService.saveClient(ClientDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @GetMapping
    public ResponseEntity<List<ClientDTO>> listClient (){
        List<ClientDTO> dto = clientService.listAll();
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientDTO> findById (@PathVariable Long id){
        Optional<ClientDTO> dto = clientService.findById(id);

        return dto.map(ResponseEntity::ok)
                .orElseThrow(()-> new ResourceNotFoundException("nenhum resultado encontrado com esse ID"));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ClientDTO> update (@PathVariable Long id, @RequestBody ClientDTO dto){
        ClientDTO client = clientService.update(id,dto);
        return ResponseEntity.ok(client);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete (@PathVariable Long id){
        clientService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
