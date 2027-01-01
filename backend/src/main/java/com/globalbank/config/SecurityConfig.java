package com.globalbank.config;

import com.globalbank.entities.UserAccount;
import com.globalbank.filters.CsrfCookieFilter;
import com.globalbank.repositories.UserAccountRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.logout.*;
import org.springframework.security.web.context.*;
import org.springframework.security.web.csrf.*;

@Configuration
public class SecurityConfig {
  @Bean
  SecurityFilterChain security(
      HttpSecurity http,
      CsrfCookieFilter filter,
      SecurityContextRepository contexts,
      CsrfTokenRequestAttributeHandler handler)
      throws Exception {
    http.cors(Customizer.withDefaults())
        .csrf(
            csrf ->
                csrf.csrfTokenRepository(CookieCsrfTokenRepository.withHttpOnlyFalse())
                    .csrfTokenRequestHandler(handler)
                    .ignoringRequestMatchers("/api/auth/login", "/api/auth/logout"))
        .securityContext(context -> context.securityContextRepository(contexts))
        .authorizeHttpRequests(
            auth ->
                auth.requestMatchers(
                        "/",
                        "/health",
                        "/actuator/health",
                        "/api/auth/login",
                        "/index.html",
                        "/app/**",
                        "/assets/**",
                        "/error")
                    .permitAll()
                    .requestMatchers(
                        "/api/auth/logout",
                        "/api/auth/current-user",
                        "/api/auth/csrf",
                        "/api/domain/**")
                    .authenticated()
                    .anyRequest()
                    .permitAll())
        .httpBasic(basic -> basic.disable())
        .formLogin(form -> form.disable());
    http.addFilterAfter(filter, CsrfFilter.class);
    return http.build();
  }

  @Bean
  UserDetailsService users(UserAccountRepository repository) {
    return username ->
        repository
            .findByUsername(username)
            .map(
                user ->
                    User.withUsername(user.getUsername())
                        .password(user.getPasswordHash())
                        .roles("USER")
                        .build())
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }

  @Bean
  PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  CommandLineRunner provision(
      UserAccountRepository users,
      PasswordEncoder encoder,
      @Value("${APP_AUTH_USERNAME:}") String username,
      @Value("${APP_AUTH_PASSWORD:}") String password) {
    return args -> {
      if (!username.isBlank() && !password.isBlank() && users.findByUsername(username).isEmpty()) {
        users.save(new UserAccount(username, encoder.encode(password)));
      }
    };
  }

  @Bean
  AuthenticationManager authentication(UserDetailsService users, PasswordEncoder encoder) {
    DaoAuthenticationProvider provider = new DaoAuthenticationProvider(users);
    provider.setPasswordEncoder(encoder);
    return new ProviderManager(provider);
  }

  @Bean
  SecurityContextRepository contexts() {
    return new HttpSessionSecurityContextRepository();
  }

  @Bean
  SecurityContextLogoutHandler logoutHandler() {
    return new SecurityContextLogoutHandler();
  }

  @Bean
  CookieClearingLogoutHandler cookies() {
    return new CookieClearingLogoutHandler("JSESSIONID", "XSRF-TOKEN");
  }

  @Bean
  CsrfTokenRequestAttributeHandler csrfHandler() {
    var handler = new CsrfTokenRequestAttributeHandler();
    handler.setCsrfRequestAttributeName(null);
    return handler;
  }
}
