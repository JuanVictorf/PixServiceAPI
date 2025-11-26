package com.financepix.pixservicerest.application.usecase;

import com.financepix.pixservicerest.application.service.DepositService;
import com.financepix.pixservicerest.domain.model.LedgerEntry;
import com.financepix.pixservicerest.domain.model.TransactionType;
import com.financepix.pixservicerest.domain.model.Wallet;
import com.financepix.pixservicerest.domain.repository.LedgerRepository;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DepositUseCaseTest {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private LedgerRepository ledgerRepository;

    @InjectMocks
    private DepositService depositService;

    @Test
    void shouldDepositAmountSuccessfully() {

        String walletId = "wallet-123";
        Wallet wallet = new Wallet(walletId, new BigDecimal("100.00"));
        BigDecimal depositAmount = new BigDecimal("50.00");

        when(walletRepository.findById(walletId)).thenReturn(Optional.of(wallet));
        when(walletRepository.save(any(Wallet.class))).thenReturn(wallet);

        depositService.deposit(walletId, depositAmount);

        assertThat(wallet.getBalance()).isEqualByComparingTo("150.00");

        ArgumentCaptor<LedgerEntry> ledgerCaptor = ArgumentCaptor.forClass(LedgerEntry.class);
        verify(ledgerRepository).save(ledgerCaptor.capture());

        LedgerEntry savedEntry = ledgerCaptor.getValue();

        assertThat(savedEntry.getWalletId()).isEqualTo(walletId);
        assertThat(savedEntry.getAmount()).isEqualByComparingTo("50.00");
        assertThat(savedEntry.getType()).isEqualTo(TransactionType.DEPOSIT);
        assertThat(savedEntry.getTimestamp()).isNotNull();

        verify(walletRepository).findById(walletId);
        verify(walletRepository).save(wallet);
    }
}
