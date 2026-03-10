package com.huddleup.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing
public class JpaConfiguration {
    /*
        https://docs.spring.io/spring-data/jpa/reference/auditing.html
     */
}
