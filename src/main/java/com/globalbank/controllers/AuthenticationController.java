package com.globalbank.controllers;

import jakarta.servlet.http.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.Map;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.*;
import org.springframework.security.web.authentication.logout.*;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {
  private final AuthenticationManager authentication;
  private final SecurityContextRepository contexts;
  private final SecurityContextLogoutHandler logout;
  private final CookieClearingLogoutHandler cookies;

  public AuthenticationController(
      AuthenticationManager authentication,
      SecurityContextRepository contexts,
      SecurityContextLogoutHandler logout,
      CookieClearingLogoutHandler cookies) {
    this.authentication = authentication;
    this.contexts = contexts;
    this.logout = logout;
    this.cookies = cookies;
  }

  public record Login(@NotBlank String username, @NotBlank String password) {}

  @PostMapping("/login")
  public ResponseEntity<Map<String, String>> login(
      @Valid @RequestBody Login login, HttpServletRequest request, HttpServletResponse response) {
    try {
      Authentication authenticated =
          authentication.authenticate(
              new UsernamePasswordAuthenticationToken(login.username(), login.password()));
      SecurityContext context = SecurityContextHolder.createEmptyContext();
      context.setAuthentication(authenticated);
      SecurityContextHolder.setContext(context);
      contexts.saveContext(context, request, response);
      return ResponseEntity.ok(Map.of("username", authenticated.getName()));
    } catch (AuthenticationException error) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
  }

  @GetMapping("/current-user")
  public ResponseEntity<Map<String, String>> current(Authentication authentication) {
    return authentication == null
        ? ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()
        : ResponseEntity.ok(Map.of("username", authentication.getName()));
  }

  @PostMapping("/logout")
  public ResponseEntity<Void> logout(
      HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
    if (authentication != null) {
      logout.logout(request, response, authentication);
      cookies.logout(request, response, authentication);
    }
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/csrf")
  public Map<String, String> csrf(CsrfToken token) {
    return Map.of("token", token.getToken());
  }
}
