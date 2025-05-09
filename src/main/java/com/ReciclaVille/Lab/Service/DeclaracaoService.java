package com.ReciclaVille.Lab.Service;

import com.ReciclaVille.Lab.DTO.DeclaracaoCreateDTO;
import com.ReciclaVille.Lab.DTO.DeclaracaoDTO;
import com.ReciclaVille.Lab.Exception.ResourceNotFoundException;
import com.ReciclaVille.Lab.Model.Cliente;
import com.ReciclaVille.Lab.Model.Declaracao;
import com.ReciclaVille.Lab.Model.ItemDeclaracao;
import com.ReciclaVille.Lab.Model.Material;
import com.ReciclaVille.Lab.Repository.ClienteRepository;
import com.ReciclaVille.Lab.Repository.DeclaracaoRepository;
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
public class DeclaracaoService {

    @Autowired
    private  ModelMapper modelMapper;

    @Autowired
    private DeclaracaoRepository declaracaoRepository;

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public DeclaracaoDTO criar (DeclaracaoCreateDTO dto){

        if (dto.getDataDaDeclaracao().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data não poder ser Futura");
        }

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado."));

        Declaracao declaracao = new Declaracao();
        declaracao.setCliente(cliente);
        declaracao.setDataDaDeclaracao(dto.getDataDaDeclaracao());
        declaracao.setDataInicial(dto.getDataInicial());
        declaracao.setDataFinal(dto.getDataFinal());

        List<ItemDeclaracao> itens = dto.getItens().stream()
                .map(itemDeclaracaoCreateDTO -> {
                    Material material = materialRepository.findById(itemDeclaracaoCreateDTO.getMaterialId())
                            .orElseThrow(() -> new EntityNotFoundException("Material não encontrado"));


                    ItemDeclaracao item = new ItemDeclaracao();
                    item.setMaterial(material);
                    item.setQuantidade(itemDeclaracaoCreateDTO.getQuantidade());
                    item.setDeclaracao(declaracao);


                    BigDecimal valorTotal = itemDeclaracaoCreateDTO.getQuantidade().multiply(material.getPercentualDeCompensacao());
                    item.setValorTotal(valorTotal);

                    return item;
                }).toList();

        BigDecimal totalDeMateriais = itens.stream()
                .map(ItemDeclaracao::getQuantidade)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalDeCompensacao = itens.stream()
                .map(ItemDeclaracao::getValorTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        declaracao.setTotalDeMateriais(totalDeMateriais);
        declaracao.setTotalDeCompensacao(totalDeCompensacao);

        Declaracao salva = declaracaoRepository.save(declaracao);

        return modelMapper.map(salva, DeclaracaoDTO.class);
    }


    public List<DeclaracaoDTO> listarDeclaracoes (){
        return declaracaoRepository.findAll().stream()
                .map(declaracao -> modelMapper.map(declaracao, DeclaracaoDTO.class))
                .collect(Collectors.toList());

    }

    public DeclaracaoDTO listarPorId (Long id){
        Declaracao declaracao = declaracaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado nesse ID "));
        return modelMapper.map(declaracao, DeclaracaoDTO.class);
    }


    public void  deletar (Long id){
        Declaracao declaracao = declaracaoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Recurso não encontrado nesse ID "));
        declaracaoRepository.deleteById(id);
    }



}
