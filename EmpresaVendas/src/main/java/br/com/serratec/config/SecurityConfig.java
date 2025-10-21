package br.com.serratec.config;

import org.springframework.context.annotation.Bean;



import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


public class SecurityConfig {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()) // desabilita CSRF para testes via Postman
				.authorizeHttpRequests(auth -> auth.anyRequest().permitAll() // permite acesso a todos os endpoints
				);
		return http.build();
	}

}
