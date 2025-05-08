package com.ReciclaVille.Lab.Service;

import com.ReciclaVille.Lab.DTO.ClienteDTO;
import com.ReciclaVille.Lab.Exception.ResourceNotFoundException;
import com.ReciclaVille.Lab.Model.Cliente;
import com.ReciclaVille.Lab.Repository.ClienteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClienteService {

    @Autowired
    private  ModelMapper modelMapper;

    @Autowired
    private  ClienteRepository clienteRepository;


    public ClienteDTO salvarCliente (ClienteDTO dto){
        Cliente cliente = modelMapper.map(dto, Cliente.class);
        Cliente salvo = clienteRepository.save(cliente);
        return modelMapper.map(salvo, ClienteDTO.class);
    }

    public List<ClienteDTO> listarTodos (){
        return clienteRepository.findAll().stream()
                .map(cliente -> modelMapper.map(cliente, ClienteDTO.class))
                .collect(Collectors.toList());
    }

    public ClienteDTO buscarPeloId (Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não Encontrado o ID: " + id));
        return modelMapper.map(cliente, ClienteDTO.class);
    }

    public ClienteDTO atualizar (Long id, ClienteDTO dto){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não Encontrado o ID: " + id));

        modelMapper.map(dto, cliente);
        Cliente clienteAtualizado = clienteRepository.save(cliente);
        return modelMapper.map(clienteAtualizado, ClienteDTO.class);
    }

    public void deletar(Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não Encontrado o ID: " + id));
        clienteRepository.delete(cliente);
    }

}
