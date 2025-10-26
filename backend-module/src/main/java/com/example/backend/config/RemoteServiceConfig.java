package com.example.backend.config;

import com.example.ejb.api.BeneficioRemoteService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jndi.JndiObjectFactoryBean;

import java.util.Properties;

@Configuration
public class RemoteServiceConfig {

    @Bean
    public BeneficioRemoteService beneficioFacade() throws Exception {
        JndiObjectFactoryBean factoryBean = new JndiObjectFactoryBean();
        factoryBean.setProxyInterface(BeneficioRemoteService.class);
        factoryBean.setLookupOnStartup(false);
        factoryBean.setCache(true);
        factoryBean.setJndiName("ejb:/sistema-beneficios/ejb-module/BeneficioFacadeBean!com.example.ejb.api.BeneficioFacade");
        factoryBean.setJndiEnvironment(new Properties());
        factoryBean.afterPropertiesSet();
        return (BeneficioRemoteService) factoryBean.getObject();
    }
}