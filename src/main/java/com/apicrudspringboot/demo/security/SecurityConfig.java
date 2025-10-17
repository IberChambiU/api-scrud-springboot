package com.apicrudspringboot.demo.security;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Registers the BearerTokenFilter for all URL patterns.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public FilterRegistrationBean<BearerTokenFilter> bearerFilterRegistration(BearerTokenFilter filter) {
        FilterRegistrationBean<BearerTokenFilter> reg = new FilterRegistrationBean<>();
        reg.setFilter(filter);
        reg.addUrlPatterns("/*");
        reg.setName("bearerTokenFilter");
        reg.setOrder(1);
        return reg;
    }
}
