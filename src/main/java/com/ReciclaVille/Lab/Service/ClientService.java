package com.ReciclaVille.Lab.Service;

import com.ReciclaVille.Lab.DTO.ClientDTO;
import com.ReciclaVille.Lab.Exception.ResourceNotFoundException;
import com.ReciclaVille.Lab.Model.Client;
import com.ReciclaVille.Lab.Repository.ClientRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClientService {

    @Autowired
    private  ModelMapper modelMapper;

    @Autowired
    private ClientRepository clientRepository;


    public ClientDTO saveClient (ClientDTO dto) throws Exception {
        Client client = modelMapper.map(dto, Client.class);

        if (client.getCnpj() != null){
            Boolean cnpjExiste = clientRepository.findByCnpj(client.getCnpj()).isPresent();

            if (cnpjExiste){
                throw new IllegalArgumentException("Já existe um cliente com esse cnpj");
            }
        }

        Client save = clientRepository.save(client);
        return modelMapper.map(save, ClientDTO.class);
    }

    public List<ClientDTO> listAll (){
        return clientRepository.findAll().stream()
                .map(client -> modelMapper.map(client, ClientDTO.class))
                .collect(Collectors.toList());
    }

    public Optional<ClientDTO> findById (Long id){
        Optional<Client> client = clientRepository.findById(id);
        return client.map(Client -> modelMapper.map(Client, ClientDTO.class));
    }

    public ClientDTO update(Long id, ClientDTO dto) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente não Encontrado o ID: " + id));

        if (dto.getName() != null) client.setName(dto.getName());
        if (dto.getCnpj() != null) client.setCnpj(dto.getCnpj());
        if (dto.getEconomicActivity() != null) client.setEconomicActivity(dto.getEconomicActivity());
        if (dto.getResponsible() != null) client.setResponsible(dto.getResponsible());

        Client updatedClient = clientRepository.save(client);
        return modelMapper.map(updatedClient, ClientDTO.class);
    }

    public void delete(Long id){
        Client client = clientRepository.findById(id)

                .orElseThrow(() -> new ResourceNotFoundException("Cliente não Encontrado o ID: " + id));
        clientRepository.delete(client);
    }

}
