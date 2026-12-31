package com.globalbank.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.globalbank.Application;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(
    classes = Application.class,
    properties = {"service.publicReads=false", "service.publicMutations=false"})
@AutoConfigureMockMvc
class ThirdPartyProviderControllerTest {
  @Autowired MockMvc mvc;

  @Test
  void modelOperationsAreDisabledByDefault() throws Exception {
    mvc.perform(get("/api/thirdPartyProviders")).andExpect(status().isForbidden());
    mvc.perform(get("/api/thirdPartyProviders/missing")).andExpect(status().isForbidden());
    mvc.perform(
            post("/api/thirdPartyProviders").contentType(MediaType.APPLICATION_JSON).content("{}"))
        .andExpect(status().isForbidden());
    mvc.perform(
            put("/api/thirdPartyProviders/missing")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
        .andExpect(status().isForbidden());
  }
}
