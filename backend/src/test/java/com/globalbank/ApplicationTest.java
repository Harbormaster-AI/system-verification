package com.globalbank;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationTest {
  @Autowired MockMvc mvc;

  @Test
  void rootIsPublic() throws Exception {
    mvc.perform(get("/")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("ok"));
  }

  @Test
  void healthUsesApplicationState() throws Exception {
    mvc.perform(get("/health")).andExpect(status().isOk()).andExpect(content().string("OK"));
  }

  @Test
  void actuatorHealthIsPublicOnTheApplicationPort() throws Exception {
    mvc.perform(get("/actuator/health"))
        .andExpect(status().isOk())
        .andExpect(content().string("OK"));
  }

  @Test
  void domainRequiresAuthentication() throws Exception {
    mvc.perform(get("/api/domain/example")).andExpect(status().is4xxClientError());
  }

  @Test
  @WithMockUser
  void authenticatedWritesRequireCsrf() throws Exception {
    mvc.perform(post("/api/domain/example")).andExpect(status().isForbidden());
  }

  @Test
  void loginWithoutCredentialsIsRejected() throws Exception {
    mvc.perform(
            post("/api/auth/login")
                .contentType("application/json")
                .content("{\"username\":\"missing\",\"password\":\"missing\"}"))
        .andExpect(status().isUnauthorized());
  }
}
