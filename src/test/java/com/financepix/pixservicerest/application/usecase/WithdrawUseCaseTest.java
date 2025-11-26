package com.financepix.pixservicerest.application.usecase;

import com.financepix.pixservicerest.application.service.WithdrawService;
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

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class WithdrawUseCaseTest {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private LedgerRepository ledgerRepository;

    @InjectMocks
    private WithdrawService withdrawService;

    @Test
    void shouldWithdrawSuccessfully() {
        String walletId = "wallet-abc";
        Wallet wallet = new Wallet(walletId, new BigDecimal("200.00"));
        BigDecimal withdrawAmount = new BigDecimal("30.00");

        when(walletRepository.findById(walletId)).thenReturn(Optional.of(wallet));
        when(walletRepository.save(any(Wallet.class))).thenReturn(wallet);

        withdrawService.withdraw(walletId, withdrawAmount);

        assertThat(wallet.getBalance()).isEqualByComparingTo("170.00");

        ArgumentCaptor<LedgerEntry> ledgerCaptor = ArgumentCaptor.forClass(LedgerEntry.class);
        verify(ledgerRepository).save(ledgerCaptor.capture());

        LedgerEntry savedEntry = ledgerCaptor.getValue();

        assertThat(savedEntry.getWalletId()).isEqualTo(walletId);
        assertThat(savedEntry.getAmount()).isEqualByComparingTo("30.00");
        assertThat(savedEntry.getType()).isEqualTo(TransactionType.WITHDRAW);

        verify(walletRepository).findById(walletId);
        verify(walletRepository).save(wallet);
    }
}
