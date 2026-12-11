package com.example.transfer;

import org.junit.jupiter.api.Test;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TransferControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createsAndThenFindsTransfer() throws Exception {
        String response = mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "test-create-001")
                        .contentType("application/json")
                        .content("""
                                {"sourceAccountId":"DEMO-001","destinationAccountId":"DEMO-002","amount":10.00}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("PENDING"))
                .andReturn().getResponse().getContentAsString();

        JsonNode body = objectMapper.readTree(response);
        String id = body.get("id").asText();

        mockMvc.perform(get("/transfers/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id));
    }

    @Test
    void rejectsInvalidTransferRequest() throws Exception {
        mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "test-invalid-001")
                        .contentType("application/json")
                        .content("""
                                {"sourceAccountId":"DEMO-001","destinationAccountId":"DEMO-001","amount":0}
                                """))
                .andExpect(status().isBadRequest());
    }
}
