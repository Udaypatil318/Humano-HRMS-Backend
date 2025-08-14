package com.humano.humanoservice.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@ComponentScan("com.humano.configservice")
@EntityScan(basePackages = "com.humano")
@EnableJpaRepositories(basePackages = {
        "com.humano.configservice.repository",
        "com.humano.humanoservice.repository"
})
public class ExternalBeanConfig {
}
