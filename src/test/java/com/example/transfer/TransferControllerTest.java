package com.example.transfer;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Testes de integração do TransferController com contas fictícias de demonstração.
 * Nenhuma operação financeira real é realizada.
 */
@SpringBootTest
@AutoConfigureMockMvc
class TransferControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired ObjectMapper objectMapper;

    @Test
    void postRetorna202ComPendingEHeaderLocation() throws Exception {
        String body = mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "ctrl-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"sourceAccountId":"ACC-001","destinationAccountId":"ACC-002","amount":100.00}
                                """))
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.status").value("PENDING"))
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(header().exists("Location"))
                .andReturn().getResponse().getContentAsString();

        JsonNode node = objectMapper.readTree(body);
        String id = node.get("id").asText();

        mockMvc.perform(get("/transfers/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.sourceAccountId").value("ACC-001"))
                .andExpect(jsonPath("$.destinationAccountId").value("ACC-002"));

        String status = "PENDING";
        for (int attempt = 0; attempt < 100 && "PENDING".equals(status); attempt++) {
            String current = mockMvc.perform(get("/transfers/{id}", id))
                    .andExpect(status().isOk())
                    .andReturn().getResponse().getContentAsString();
            status = objectMapper.readTree(current).get("status").asText();
            if ("PENDING".equals(status)) {
                Thread.sleep(10);
            }
        }
        org.junit.jupiter.api.Assertions.assertEquals("COMPLETED", status,
                "O processador assíncrono deve concluir a transferência válida");
    }

    @Test
    void postSemIdempotencyKeyRetorna422() throws Exception {
        mockMvc.perform(post("/transfers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"sourceAccountId":"ACC-001","destinationAccountId":"ACC-002","amount":100.00}
                                """))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void postComValorAbaixoDoMinimoRetorna422() throws Exception {
        mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "ctrl-min-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"sourceAccountId":"ACC-001","destinationAccountId":"ACC-002","amount":0.00}
                                """))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void postComValorAcimaDoMaximoRetorna422() throws Exception {
        mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "ctrl-max-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"sourceAccountId":"ACC-001","destinationAccountId":"ACC-002","amount":10000.01}
                                """))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void postComContasIguaisRetorna422() throws Exception {
        mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "ctrl-same-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"sourceAccountId":"ACC-001","destinationAccountId":"ACC-001","amount":50.00}
                                """))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void postComContaOrigemInexistenteRetorna422() throws Exception {
        mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "ctrl-src-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"sourceAccountId":"ACC-999","destinationAccountId":"ACC-002","amount":50.00}
                                """))
                .andExpect(status().isUnprocessableEntity());
    }

    @Test
    void idempotenciaComMesmoPedidoRetornaExistente() throws Exception {
        String content = """
                {"sourceAccountId":"ACC-001","destinationAccountId":"ACC-003","amount":10.00}
                """;

        String first = mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "ctrl-idem-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(content))
                .andExpect(status().isAccepted())
                .andReturn().getResponse().getContentAsString();

        String second = mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "ctrl-idem-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(content))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        String id1 = objectMapper.readTree(first).get("id").asText();
        String id2 = objectMapper.readTree(second).get("id").asText();
        assert id1.equals(id2) : "Idempotência falhou: IDs diferentes para a mesma chave";
    }

    @Test
    void idempotenciaComCorpoDiferenteRetorna409() throws Exception {
        mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "ctrl-conflict-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"sourceAccountId":"ACC-001","destinationAccountId":"ACC-002","amount":10.00}
                                """))
                .andExpect(status().isAccepted());

        mockMvc.perform(post("/transfers")
                        .header("Idempotency-Key", "ctrl-conflict-001")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"sourceAccountId":"ACC-001","destinationAccountId":"ACC-002","amount":99.00}
                                """))
                .andExpect(status().isConflict());
    }

    @Test
    void getDeTransferenciaInexistenteRetorna404() throws Exception {
        mockMvc.perform(get("/transfers/{id}", java.util.UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }
}
