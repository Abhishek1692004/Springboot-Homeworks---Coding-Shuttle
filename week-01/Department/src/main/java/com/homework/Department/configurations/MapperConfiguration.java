package com.homework.Department.configurations;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfiguration {
    @Bean
    public ModelMapper createInstanceOfModelMapper(){
        return new ModelMapper();
    }
}
