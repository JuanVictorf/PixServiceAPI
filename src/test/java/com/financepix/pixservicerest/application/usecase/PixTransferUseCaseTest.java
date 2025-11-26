package com.financepix.pixservicerest.application.usecase;

import com.financepix.pixservicerest.application.service.PixTransferService;
import com.financepix.pixservicerest.domain.model.LedgerEntry;
import com.financepix.pixservicerest.domain.model.PixTransfer;
import com.financepix.pixservicerest.domain.model.PixTransferStatus;
import com.financepix.pixservicerest.domain.model.TransactionType;
import com.financepix.pixservicerest.domain.model.Wallet;
import com.financepix.pixservicerest.domain.repository.IdempotencyRepository;
import com.financepix.pixservicerest.domain.repository.LedgerRepository;
import com.financepix.pixservicerest.domain.repository.PixTransferRepository;
import com.financepix.pixservicerest.domain.repository.WalletRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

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
public class PixTransferUseCaseTest {
    @Mock
    private WalletRepository walletRepository;

    @Mock
    private LedgerRepository ledgerRepository;

    @Mock
    private IdempotencyRepository idempotencyRepository;

    @Mock
    private PixTransferRepository pixTransferRepository;

    @InjectMocks
    private PixTransferService pixTransferService;

    @Test
    void shouldPerformPixTransferSuccessfully() {
        String fromId = "wallet-1";
        String toId = "wallet-2";
        String idempotencyKey = "123";

        Wallet origin = new Wallet(fromId, new BigDecimal("300.00"));
        Wallet destination = new Wallet(toId, new BigDecimal("100.00"));

        when(idempotencyRepository.exists(idempotencyKey)).thenReturn(false);
        when(walletRepository.findById(fromId)).thenReturn(Optional.of(origin));
        when(walletRepository.findById(toId)).thenReturn(Optional.of(destination));
        when(walletRepository.save(any(Wallet.class))).thenAnswer(i -> i.getArguments()[0]);
        when(pixTransferRepository.save(any(PixTransfer.class))).thenAnswer(i -> i.getArguments()[0]);

        pixTransferService.transfer(fromId, toId, new BigDecimal("50.00"), idempotencyKey);

        assertThat(origin.getBalance()).isEqualByComparingTo("250.00");
        assertThat(destination.getBalance()).isEqualByComparingTo("150.00");

        ArgumentCaptor<LedgerEntry> ledgerCaptor = ArgumentCaptor.forClass(LedgerEntry.class);
        verify(ledgerRepository, times(2)).save(ledgerCaptor.capture());

        LedgerEntry sendEntry = ledgerCaptor.getAllValues().get(0);
        LedgerEntry receiveEntry = ledgerCaptor.getAllValues().get(1);

        assertThat(sendEntry.getType()).isEqualTo(TransactionType.PIX_SEND);
        assertThat(receiveEntry.getType()).isEqualTo(TransactionType.PIX_RECEIVE);

        ArgumentCaptor<PixTransfer> pixCaptor = ArgumentCaptor.forClass(PixTransfer.class);
        verify(pixTransferRepository).save(pixCaptor.capture());

        PixTransfer transfer = pixCaptor.getValue();

        assertThat(transfer.getFromWalletId()).isEqualTo(fromId);
        assertThat(transfer.getToWalletId()).isEqualTo(toId);
        assertThat(transfer.getAmount()).isEqualByComparingTo("50.00");
        assertThat(transfer.getStatus()).isEqualTo(PixTransferStatus.PENDING);
        assertThat(transfer.getEndToEndId()).isNotNull();

        verify(idempotencyRepository).register(idempotencyKey);
    }

}
