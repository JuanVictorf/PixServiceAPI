package com.financepix.pixservicerest.application.usecase;

import com.financepix.pixservicerest.application.service.GetWalletBalanceService;
import com.financepix.pixservicerest.domain.model.Wallet;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GetBalanceUseCaseTest {

    @Mock
    private WalletRepository walletRepository;

    @InjectMocks
    private GetWalletBalanceService getWalletBalanceService;

    @Test
    void shouldReturnCurrentBalance() {
        String walletId = "wallet-999";
        Wallet wallet = new Wallet(walletId, new BigDecimal("350.00"));

        when(walletRepository.findById(walletId)).thenReturn(Optional.of(wallet));

        BigDecimal balance = getWalletBalanceService.getBalance(walletId);

        assertThat(balance).isEqualByComparingTo("350.00");
        verify(walletRepository).findById(walletId);
    }

}
