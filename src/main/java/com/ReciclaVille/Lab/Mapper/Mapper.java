package com.ReciclaVille.Lab.Mapper;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;

public class Mapper  {

    @Bean
    private ModelMapper modelMapper() {
        return new ModelMapper();
    }



}
