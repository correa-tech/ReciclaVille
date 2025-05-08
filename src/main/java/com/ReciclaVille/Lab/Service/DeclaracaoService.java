package com.ReciclaVille.Lab.Service;

import com.ReciclaVille.Lab.DTO.DeclaracaoCreateDTO;
import com.ReciclaVille.Lab.DTO.DeclaracaoDTO;
import com.ReciclaVille.Lab.Model.Cliente;
import com.ReciclaVille.Lab.Model.Declaracao;
import com.ReciclaVille.Lab.Repository.ClienteRepository;
import com.ReciclaVille.Lab.Repository.DeclaracaoRepository;
import com.ReciclaVille.Lab.Repository.MaterialRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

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


        return modelMapper.map(cliente, DeclaracaoDTO.class); //improvisado, só pra não ir com erro
    }


}
