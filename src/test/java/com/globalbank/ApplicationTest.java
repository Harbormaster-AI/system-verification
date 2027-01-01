package com.globalbank;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class ApplicationTest {
  @Autowired MockMvc mvc;

  @Test
  void publicRootIsModelIndependent() throws Exception {
    mvc.perform(get("/")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("ok"));
  }

  @Test
  void graphLabelsAreAvailable() throws Exception {
    mvc.perform(get("/entities")).andExpect(status().isOk()).andExpect(jsonPath("$").isArray());
  }

  @Test
  void invalidGraphLabelIsRejected() throws Exception {
    mvc.perform(get("/search").param("entity", "NotAModelEntity").param("q", "test"))
        .andExpect(status().isBadRequest());
  }
}
