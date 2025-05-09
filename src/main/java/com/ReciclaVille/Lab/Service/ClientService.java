package com.ReciclaVille.Lab.Service;

import com.ReciclaVille.Lab.DTO.ClientDTO;
import com.ReciclaVille.Lab.Exception.ResourceNotFoundException;
import com.ReciclaVille.Lab.Model.Client;
import com.ReciclaVille.Lab.Repository.ClientRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {

    @Autowired
    private  ModelMapper modelMapper;

    @Autowired
    private ClientRepository clientRepository;


    public ClientDTO saveClient (ClientDTO dto){
        Client client = modelMapper.map(dto, Client.class);
        Client save = clientRepository.save(client);
        return modelMapper.map(save, ClientDTO.class);
    }

    public List<ClientDTO> listAll (){
        return clientRepository.findAll().stream()
                .map(client -> modelMapper.map(client, ClientDTO.class))
                .collect(Collectors.toList());
    }

    public ClientDTO findById (Long id){
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não Encontrado nesse ID: " + id));
        return modelMapper.map(client, ClientDTO.class);
    }

    public ClientDTO update (Long id, ClientDTO dto){
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não Encontrado o ID: " + id));

        modelMapper.map(dto, client);
        Client updatedClient = clientRepository.save(client);
        return modelMapper.map(updatedClient, ClientDTO.class);
    }

    public void delete(Long id){
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não Encontrado o ID: " + id));
        clientRepository.delete(client);
    }

}
