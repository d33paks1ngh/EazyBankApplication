package com.Security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Profile("prod")
@Configuration
public class ProjectSecurityProdConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
               // .requiresChannel(rcc->rcc.anyRequest().requiresSecure()) // use to filter http request and allow only the https secure requests.
                .csrf(csrf -> csrf.disable()) // disable for APIs (enable in production with care)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**", "/notice", "/contact","/register").permitAll() // public endpoints
                        .anyRequest().authenticated()               // everything else secure
                )
                .formLogin(Customizer.withDefaults())   // default login page
                .httpBasic(Customizer.withDefaults());  // for REST tools

        return http.build();
    }


    // remove this to create our own custom implimentation of userDetailService;
//    @Bean
//    public UserDetailsService userDetailsService(DataSource dataSource) {
//        return new JdbcUserDetailsManager(dataSource);
//    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }
}
