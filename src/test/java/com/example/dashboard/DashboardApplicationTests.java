package com.example.dashboard;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class DashboardApplicationTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void statsEndpointReturnsData() throws Exception {
        mvc.perform(get("/api/stats"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.users").value(248))
            .andExpect(jsonPath("$.sales.length()").value(6));
    }

    @Test
    void dashboardPageIsServed() throws Exception {
        mvc.perform(get("/"))
            .andExpect(status().isOk());
    }
}
