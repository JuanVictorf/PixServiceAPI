package com.financepix.pixservicerest.application.usecase;

import com.financepix.pixservicerest.application.service.CreateWalletService;
import com.financepix.pixservicerest.domain.model.Wallet;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CreateWalletUseCaseTest {

    @Mock
    private WalletRepository walletRepository;

    @InjectMocks
    private CreateWalletService createWalletService;

    @Test
    void shouldCreateWalletWithZeroBalance() {

        UUID id = UUID.randomUUID();
        Wallet expected = new Wallet(id.toString(), BigDecimal.ZERO);

        when(walletRepository.save(any(Wallet.class))).thenReturn(expected);

        Wallet created = createWalletService.create();

        assertThat(created).isNotNull();
        assertThat(created.getId()).isEqualTo(id.toString());
        assertThat(created.getBalance()).isEqualByComparingTo(BigDecimal.ZERO);
    }

}
