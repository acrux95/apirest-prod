package com.acrux95.apirest_prod.configuration;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AutorConfig {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
