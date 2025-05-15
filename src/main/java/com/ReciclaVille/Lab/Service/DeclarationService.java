package com.ReciclaVille.Lab.Service;

import com.ReciclaVille.Lab.DTO.CreateDTODeclaration;
import com.ReciclaVille.Lab.DTO.StatementsDTO;
import com.ReciclaVille.Lab.Exception.ResourceNotFoundException;
import com.ReciclaVille.Lab.Model.Client;
import com.ReciclaVille.Lab.Model.ItemDeclaration;
import com.ReciclaVille.Lab.Model.Statements;
import com.ReciclaVille.Lab.Model.Material;
import com.ReciclaVille.Lab.Repository.ClientRepository;
import com.ReciclaVille.Lab.Repository.DeclarationRepository;
import com.ReciclaVille.Lab.Repository.ItemDeclarationRepository;
import com.ReciclaVille.Lab.Repository.MaterialRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeclarationService {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private DeclarationRepository declarationRepository;

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ItemDeclarationRepository itemDeclarationRepository;  // Novo repositório para salvar os itens

    @Transactional
    public StatementsDTO create(CreateDTODeclaration dto) {

        if (dto.getDeclarationDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data não pode ser futura");
        }

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado."));

        Statements statements = new Statements();
        statements.setClient(client);
        statements.setDeclarationDate(dto.getDeclarationDate());
        statements.setStartDate(dto.getStartDate());
        statements.setEndDate(dto.getEndDate());

        List<ItemDeclaration> items = dto.getItems().stream().map(itemDTO -> {
            Material material = materialRepository.findById(itemDTO.getMaterialId())
                    .orElseThrow(() -> new EntityNotFoundException("Material não encontrado"));

            ItemDeclaration item = new ItemDeclaration();
            item.setMaterial(material);
            item.setQuantity(itemDTO.getQuantity());
            item.setStatements(statements);
            item.setTotalValue(itemDTO.getQuantity().multiply(material.getCompensationPercentage()));

            return item;
        }).toList();

        BigDecimal totalMaterials = items.stream()
                .map(ItemDeclaration::getQuantity)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalCompensation = items.stream()
                .map(ItemDeclaration::getTotalValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        statements.setItems(items);
        statements.setTotalMaterials(totalMaterials);
        statements.setTotalCompensation(totalCompensation);

        Statements saved = declarationRepository.save(statements);

        // Garante carregamento completo antes de mapear
        Statements full = declarationRepository.findById(saved.getId())
                .orElseThrow(() -> new EntityNotFoundException("Erro ao carregar declaração completa"));

        return modelMapper.map(full, StatementsDTO.class);
    }


    // Listagem de todas as declarações
    public List<StatementsDTO> listAllDeclaration() {
        return declarationRepository.findAll().stream()
                .map(statements -> modelMapper.map(statements, StatementsDTO.class))
                .collect(Collectors.toList());
    }

    // Busca por ID
    public StatementsDTO findById(Long id) {
        Statements statements = declarationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado nesse ID"));
        return modelMapper.map(statements, StatementsDTO.class);
    }

    // Exclusão de declaração
    public void delete(Long id) {
        Statements statements = declarationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado nesse ID"));
        declarationRepository.deleteById(id);
    }
}
