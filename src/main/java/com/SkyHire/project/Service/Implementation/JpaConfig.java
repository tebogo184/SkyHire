package com.SkyHire.project.Service.Implementation;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.SkyHire.project.Repository")
@EntityScan(basePackages = "com.SkyHire.project.Entity")
public class JpaConfig {
}
