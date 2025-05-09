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
    private  ModelMapper modelMapper;

    @Autowired
    private DeclarationRepository declarationRepository;

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Transactional
    public StatementsDTO create (CreateDTODeclaration dto){

        if (dto.getDeclarationDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data não poder ser Futura");
        }

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado."));

        Statements statements = new Statements();
        statements.setClient(client);
        statements.setDeclarationDate(dto.getDeclarationDate());
        statements.setStartDate(dto.getStartDate());
        statements.setEndDate(dto.getEndDate());

        List<ItemDeclaration> items = dto.getItems().stream()
                .map(itemDeclarationCreateDTO -> {
                    Material material = materialRepository.findById(itemDeclarationCreateDTO.getMaterialId())
                            .orElseThrow(() -> new EntityNotFoundException("Material não encontrado"));


                    ItemDeclaration item = new ItemDeclaration();
                    item.setMaterial(material);
                    item.setAmount(itemDeclarationCreateDTO.getAmount());
                    item.setStatements(statements);


                    BigDecimal totalValue = item.getAmount().multiply(material.getCompensationPercentage());
                    item.setTotalValue(totalValue);

                    return item;
                }).toList();

        BigDecimal totalMaterials = items.stream()
                .map(ItemDeclaration::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalCompensation = items.stream()
                .map(ItemDeclaration::getTotalValue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        statements.setTotalMaterials(totalMaterials);
        statements.setTotalCompensation(totalCompensation);

        Statements saved = declarationRepository.save(statements);

        return modelMapper.map(saved, StatementsDTO.class);
    }


    public List<StatementsDTO> listarDeclaracoes (){
        return declarationRepository.findAll().stream()
                .map(statements -> modelMapper.map(statements, StatementsDTO.class))
                .collect(Collectors.toList());

    }

    public StatementsDTO listDeclarations (Long id){
        Statements statements = declarationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado nesse ID "));
        return modelMapper.map(statements, StatementsDTO.class);
    }


    public void  delete (Long id){
        Statements statements = declarationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado nesse ID "));
        declarationRepository.deleteById(id);
    }



}
