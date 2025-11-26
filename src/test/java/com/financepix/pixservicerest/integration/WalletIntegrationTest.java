package com.financepix.pixservicerest.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class WalletIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private String walletId;

    @BeforeEach
    void setUp() throws Exception {
        MvcResult result = mockMvc.perform(post("/wallets")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andReturn();

        String response = result.getResponse().getContentAsString();
        walletId = objectMapper.readTree(response).path("id").asText();
    }

    @Test
    void shouldCreateWalletSuccessfully() throws Exception {
        mockMvc.perform(post("/wallets")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.balance").value(0.00));
    }

    @Test
    void shouldGetWalletBalance() throws Exception {
        mockMvc.perform(get("/wallets/" + walletId + "/balance")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("0.00"));
    }

    @Test
    void shouldReturnWalletBalance() throws Exception {
        mockMvc.perform(get("/wallets/" + walletId + "/balance")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string(not(emptyString())));
    }

    @Test
    void shouldDepositAmountSuccessfully() throws Exception {
        mockMvc.perform(get("/wallets/" + walletId + "/balance")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("0.00"));

        BigDecimal depositAmount = new BigDecimal("100.50");
        mockMvc.perform(post("/wallets/" + walletId + "/deposit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format("{\"amount\": %s}", depositAmount)))
                .andExpect(status().isOk());

        mockMvc.perform(get("/wallets/" + walletId + "/balance")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("100.50"));
    }

    @Test
    void shouldWithdrawAmountSuccessfully() throws Exception {
        BigDecimal depositAmount = new BigDecimal("200.00");
        mockMvc.perform(post("/wallets/" + walletId + "/deposit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format("{\"amount\": %s}", depositAmount)));

        mockMvc.perform(get("/wallets/" + walletId + "/balance")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("200.00"));

        BigDecimal withdrawAmount = new BigDecimal("50.25");
        mockMvc.perform(post("/wallets/" + walletId + "/withdraw")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format("{\"amount\": %s}", withdrawAmount)))
                .andExpect(status().isOk());

        mockMvc.perform(get("/wallets/" + walletId + "/balance")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("149.75"));
    }

    @Test
    void shouldWithdrawSuccessfully() throws Exception {
        BigDecimal depositAmount = new BigDecimal("200.00");
        mockMvc.perform(post("/wallets/" + walletId + "/deposit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format("{\"amount\": %s}", depositAmount)))
                .andExpect(status().isOk());

        BigDecimal withdrawAmount = new BigDecimal("100.00");
        mockMvc.perform(post("/wallets/" + walletId + "/withdraw")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format("{\"amount\": %s}", withdrawAmount)))
                .andExpect(status().isOk());
    }

    @Test
    void shouldDepositSuccessfully() throws Exception {
        BigDecimal depositAmount = new BigDecimal("100.00");
        
        mockMvc.perform(post("/wallets/" + walletId + "/deposit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(String.format("{\"amount\": %s}", depositAmount)))
                .andExpect(status().isOk());
    }
}
