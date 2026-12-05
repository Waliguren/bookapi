package daaw.bookapi.infrastructure.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import
org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import
org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import daaw.bookapi.presentation.filters.AuthenticationFilter;

@Configuration
public class SecurityConfig {

  @Bean
  public SecurityFilterChain securityFilterChain(
    HttpSecurity http,
    AuthenticationFilter authenticationFilter
  ) throws Exception {

    return http
      .csrf(csrf -> csrf.disable())
      .cors(cors -> {})
      .sessionManagement(session -> session
        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)

      )
      .addFilterBefore(
          authenticationFilter,
          UsernamePasswordAuthenticationFilter.class
      )
      .authorizeHttpRequests(auth -> auth
        .requestMatchers("/api/auth/**").permitAll() .requestMatchers(HttpMethod.GET, "/api/books/**").permitAll() .requestMatchers(HttpMethod.POST, "/api/books").hasRole("ADMIN") .requestMatchers("/h2-console/**").permitAll()
        .anyRequest().authenticated()
      )
      .headers(headers -> headers.frameOptions(frame -> frame.disable()))
      .build();
  }
}
