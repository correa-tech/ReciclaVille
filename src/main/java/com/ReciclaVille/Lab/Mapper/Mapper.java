package com.ReciclaVille.Lab.Mapper;

import com.ReciclaVille.Lab.DTO.ItemDeclarationDTO;
import com.ReciclaVille.Lab.Model.ItemDeclaration;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Mapper  {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();

        mapper.typeMap(ItemDeclaration.class, ItemDeclarationDTO.class).addMappings(map -> {
            map.map(src -> src.getMaterial().getId(), ItemDeclarationDTO::setMaterialId);
            map.map(src -> src.getMaterial().getName(), ItemDeclarationDTO::setNameMaterial);
        });

        return mapper;
    }


}
