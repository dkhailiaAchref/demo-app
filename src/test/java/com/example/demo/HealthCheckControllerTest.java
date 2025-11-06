package com.example.demo;

import com.example.demo.infrastructure.api.controller.HealthCheckController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

import static org.assertj.core.api.Fail.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HealthCheckController.class)
public class HealthCheckControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void healthCheck_ReturnsOkStatusAndExpectedFields() throws Exception {
        // When & Then
        MvcResult result = mockMvc.perform(get("/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").exists())
                .andExpect(jsonPath("$.timestamp").exists())
                .andExpect(jsonPath("$.service").exists())
                .andReturn();

        // Get response content and verify the values
        String content = result.getResponse().getContentAsString();
        Map response = objectMapper.readValue(content, Map.class);
        
        assertEquals("UP", response.get("status"));
        assertEquals("Demo Application", response.get("service"));
        assertNotNull(response.get("timestamp"));
        
        // Verify timestamp is a valid long number
        try {
            Long.parseLong(response.get("timestamp").toString());
        } catch (NumberFormatException e) {
            fail("Timestamp should be a valid number");
        }
    }
}
