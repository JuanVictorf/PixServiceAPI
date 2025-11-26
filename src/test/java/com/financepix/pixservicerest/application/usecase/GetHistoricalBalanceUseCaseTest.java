package com.financepix.pixservicerest.application.usecase;

import com.financepix.pixservicerest.application.service.GetHistoricalBalanceService;
import com.financepix.pixservicerest.domain.model.LedgerEntry;
import com.financepix.pixservicerest.domain.model.TransactionType;
import com.financepix.pixservicerest.domain.model.Wallet;
import com.financepix.pixservicerest.domain.repository.LedgerRepository;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GetHistoricalBalanceUseCaseTest {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private LedgerRepository ledgerRepository;

    @InjectMocks
    private GetHistoricalBalanceService getHistoricalBalanceService;

    @Test
    void shouldCalculateHistoricalBalance() {
        String walletId = "wallet-xyz";
        Instant at = Instant.parse("2025-01-10T10:00:00Z");

        Wallet wallet = new Wallet(walletId, new BigDecimal("0"));
        when(walletRepository.findById(walletId)).thenReturn(Optional.of(wallet));

        LedgerEntry e1 = new LedgerEntry(
                "1", walletId, TransactionType.DEPOSIT,
                new BigDecimal("100.00"),
                Instant.parse("2025-01-01T10:00:00Z")
        );

        LedgerEntry e2 = new LedgerEntry(
                "2", walletId, TransactionType.WITHDRAW,
                new BigDecimal("30.00"),
                Instant.parse("2025-01-05T15:00:00Z")
        );

        LedgerEntry e3 = new LedgerEntry(
                "3", walletId, TransactionType.PIX_RECEIVE,
                new BigDecimal("50.00"),
                Instant.parse("2025-01-09T09:00:00Z")
        );

        when(ledgerRepository.findByWalletIdAndTimestampBefore(walletId, at))
                .thenReturn(List.of(e1, e2, e3));

        BigDecimal result = getHistoricalBalanceService.getBalanceAt(walletId, at);

        assertThat(result).isEqualByComparingTo("120.00");

        verify(walletRepository).findById(walletId);
        verify(ledgerRepository).findByWalletIdAndTimestampBefore(walletId, at);
    }
}
