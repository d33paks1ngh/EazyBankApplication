package com.Security.config;

import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import java.util.Collections;

@Profile("prod")
@Configuration
public class ProjectSecurityProdConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
               // .requiresChannel(rcc->rcc.anyRequest().requiresSecure()) // use to filter http request and allow only the https secure requests.

//                .cors(corsConfig->corsConfig.configurationSource(new CorsConfigurationSource() {
//                    @Override
//                    public @Nullable CorsConfiguration getCorsConfiguration(HttpServletRequest request) {
//                        CorsConfiguration config=new CorsConfiguration();
//                        config.setAllowedOrigins(Collections.singletonList("http://localhost:4200"));
//                        config.setAllowedMethods(Collections.singletonList("*"));
//                        config.setAllowCredentials(true);
//                        config.setAllowedHeaders(Collections.singletonList("*"));
//                        config.setMaxAge(3600L);
//                        return config;
//                    }
//                }))
                .csrf(csrf -> csrf.disable()) // disable for APIs (enable in production with care)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/public/**", "/notices", "/contact","/register").permitAll() // public endpoints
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
