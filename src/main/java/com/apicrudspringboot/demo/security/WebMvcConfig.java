package com.apicrudspringboot.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    private final PasetoInterceptor pasetoInterceptor;

    @Autowired
    public WebMvcConfig(PasetoInterceptor pasetoInterceptor) {
        this.pasetoInterceptor = pasetoInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(pasetoInterceptor);
    }
}
