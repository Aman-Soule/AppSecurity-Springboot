
package com.example.appsecurity1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AuthorizeHttpRequestsConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ProjectSecurity {

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) {
        http.authorizeHttpRequests((requests) -> requests
                        .requestMatchers("/notifications", "/contacts").permitAll()
                        .requestMatchers("/balance", "/cards", "/loans", "/myAcount", "/welcome").authenticated())

                //http.formLogin(Customizer.withDefaults());

                .formLogin(flc -> flc.disable())
                .httpBasic(Customizer.withDefaults());
        // http.httpBasic(Customizer.withDefaults());
        return http.build();
    }
}
