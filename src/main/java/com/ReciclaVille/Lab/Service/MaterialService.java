package com.ReciclaVille.Lab.Service;

import com.ReciclaVille.Lab.DTO.MaterialDTO;
import com.ReciclaVille.Lab.Exception.ResourceNotFoundException;
import com.ReciclaVille.Lab.Model.Material;
import com.ReciclaVille.Lab.Repository.MaterialRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaterialService {

    @Autowired
    private  ModelMapper modelMapper;

    @Autowired
    private  MaterialRepository materialRepository;


    public MaterialDTO salvar (MaterialDTO dto){
        Material material = modelMapper.map(dto, Material.class);
        Material salvo = materialRepository.save(material);
        return modelMapper.map(salvo, MaterialDTO.class);
    }

    public List<MaterialDTO> consultarMaterial (){
        return materialRepository.findAll().stream()
                .map(material -> modelMapper.map(material, MaterialDTO.class))
                .collect(Collectors.toList());
    }

    public MaterialDTO buscarPeloId (Long id){
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Não há nenhuma resultado para esse ID"));
        return modelMapper.map(material, MaterialDTO.class);
    }


    public MaterialDTO atualizar (Long id, MaterialDTO dto){

        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Não há nenhuma resultado para esse ID"));

        modelMapper.map(dto, material);
        Material materialAtualizado = materialRepository.save(material);
        return modelMapper.map(materialAtualizado, MaterialDTO.class);
    }


    public void deletar (Long id){
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Não há nenhuma resultado para esse ID"));
        materialRepository.deleteById(id);
    }


}
