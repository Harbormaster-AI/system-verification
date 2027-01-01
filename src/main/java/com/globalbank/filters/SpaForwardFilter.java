package com.globalbank.filters;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import org.springframework.stereotype.Component;

@Component
public class SpaForwardFilter implements Filter {
  @Override
  public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
      throws IOException, ServletException {
    HttpServletRequest req = (HttpServletRequest) request;
    String path = req.getRequestURI();
    if (path.equals("/")
        || path.equals("/health")
        || path.startsWith("/api")
        || path.startsWith("/actuator")
        || path.startsWith("/assets")
        || path.startsWith("/app")
        || path.contains(".")) {
      chain.doFilter(request, response);
      return;
    }
    req.getRequestDispatcher("/index.html").forward(request, response);
  }
}
