package com.example.transfer;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class TransferTest {
    @Test
    void createsPendingTransferForFictitiousAccounts() {
        Transfer transfer = Transfer.request("DEMO-001", "DEMO-002", new BigDecimal("10.00"));
        assertNotNull(transfer.id());
        assertEquals(Transfer.Status.PENDING, transfer.status());
        assertEquals(new BigDecimal("10.00"), transfer.amount());
    }

    @Test
    void rejectsNonPositiveAmount() {
        assertThrows(IllegalArgumentException.class,
                () -> Transfer.request("DEMO-001", "DEMO-002", BigDecimal.ZERO));
    }

    @Test
    void rejectsSameSourceAndDestination() {
        assertThrows(IllegalArgumentException.class,
                () -> Transfer.request("DEMO-001", "DEMO-001", BigDecimal.ONE));
    }
}
