package com.gestion.service.api.config;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JavaConfig {

    @Bean
    public Mapper dozerBeanInit ()
    {
        return DozerBeanMapperBuilder.buildDefault();
    }
}
