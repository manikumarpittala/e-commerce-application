package com.ecommerce.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.ecommerce.security.JWTFilter;
import com.ecommerce.security.JwtAccessDeniedHandler;
import com.ecommerce.security.JwtAuthenticationEntryPoint;

@Configuration
@EnableMethodSecurity
public class Config {
	
	 @Autowired
	 JWTFilter jwtFilter;
	 
	 @Autowired
     JwtAuthenticationEntryPoint authEntryPoint;
	 
	 @Autowired
	 JwtAccessDeniedHandler accessDeniedHandler;

	  @Bean
	  public BCryptPasswordEncoder passwordEncoder() {
		 return new BCryptPasswordEncoder();
	}
	  
	  @Bean
	  public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	     return config.getAuthenticationManager();
	    }
	  
	    @Bean
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http
	            .csrf(csrf -> csrf.disable())
	            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
	            .exceptionHandling(ex -> ex
	                .authenticationEntryPoint(authEntryPoint)
	                .accessDeniedHandler(accessDeniedHandler))
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/api/auth/**").permitAll()
	                .requestMatchers(HttpMethod.GET, "/api/categories/**").permitAll()
	                .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()
	                .requestMatchers(HttpMethod.GET, "/uploads/**").permitAll()
	                .requestMatchers("/api/admin/**").hasRole("ADMIN")
	                .anyRequest().authenticated()
	            )
	            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

	        return http.build();
	    }
	}
	

