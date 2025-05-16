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
import java.util.Optional;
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
    private ItemDeclarationRepository itemDeclarationRepository;

    @Transactional
    public StatementsDTO create(CreateDTODeclaration dto) {

        // Validação: início não pode ser após o fim
        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            throw new IllegalArgumentException("A data de início não pode ser após a data de fim.");
        }

        // Validação: deve conter ao menos um item
        if (dto.getItems() == null || dto.getItems().isEmpty()) {
            throw new IllegalArgumentException("A declaração deve conter ao menos um item.");
        }

        // Busca do cliente
        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado."));

        // Criação da declaração
        Statements statements = new Statements();
        statements.setClient(client);
        statements.setDeclarationDate(LocalDate.now()); // Data definida automaticamente
        statements.setStartDate(dto.getStartDate());
        statements.setEndDate(dto.getEndDate());

        // Criação dos itens
        List<ItemDeclaration> items = dto.getItems().stream().map(itemDTO -> {
            Material material = materialRepository.findById(itemDTO.getMaterialId())
                    .orElseThrow(() -> new EntityNotFoundException("Material não encontrado."));

            ItemDeclaration item = new ItemDeclaration();
            item.setMaterial(material);
            item.setQuantity(itemDTO.getQuantity());
            item.setStatements(statements);
            item.setTotalValue(itemDTO.getQuantity().multiply(material.getCompensationPercentage()));

            return item;
        }).toList();

        // Cálculos de totais
        BigDecimal totalMaterials = items.stream()
                .map(ItemDeclaration::getQuantity)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalCompensation = items.stream()
                .map(ItemDeclaration::getTotalValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Finaliza a declaração
        statements.setItems(items);
        statements.setTotalMaterials(totalMaterials);
        statements.setTotalCompensation(totalCompensation);

        // Salva no banco
        Statements saved = declarationRepository.save(statements);

        // Busca novamente para garantir que os itens estejam carregados
        Statements full = declarationRepository.findById(saved.getId())
                .orElseThrow(() -> new EntityNotFoundException("Erro ao carregar declaração completa."));

        return modelMapper.map(full, StatementsDTO.class);
    }

    // Listar todas as declarações
    public List<StatementsDTO> listAllDeclaration() {
        return declarationRepository.findAll().stream()
                .map(statements -> modelMapper.map(statements, StatementsDTO.class))
                .collect(Collectors.toList());
    }

    // Buscar por ID
    public Optional<StatementsDTO> findById(Long id) {
        return declarationRepository.findById(id)
                .map(statements -> modelMapper.map(statements, StatementsDTO.class));
    }

    // Excluir por ID
    public void delete(Long id) {
        Statements statements = declarationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado nesse ID."));
        declarationRepository.deleteById(id);
    }
}
