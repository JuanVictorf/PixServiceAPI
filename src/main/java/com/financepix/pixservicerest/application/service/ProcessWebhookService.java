package com.financepix.pixservicerest.application.service;

import com.financepix.pixservicerest.application.usecase.ProcessWebhookUseCase;
import com.financepix.pixservicerest.domain.model.PixTransfer;
import com.financepix.pixservicerest.domain.model.PixTransferStatus;
import com.financepix.pixservicerest.domain.model.WebhookEvent;
import com.financepix.pixservicerest.domain.repository.PixTransferRepository;
import com.financepix.pixservicerest.domain.repository.WebhookEventRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Log4j2
@Service
public class ProcessWebhookService implements ProcessWebhookUseCase {

    private final WebhookEventRepository webhookEventRepository;
    private final PixTransferRepository pixTransferRepository;

    public ProcessWebhookService(WebhookEventRepository webhookEventRepository, PixTransferRepository pixTransferRepository){
        this.webhookEventRepository = webhookEventRepository;
        this.pixTransferRepository = pixTransferRepository;
    }

    @Override
    @Transactional
    public void process(String eventId, String endToEndId, String eventType, Instant occurredAt){

        if(webhookEventRepository.exists(eventId)){
            log.info("[WEBHOOK] Event has already been processed. eventId={} , endToEndId={}", eventId, endToEndId);
            return;
        }

        WebhookEvent webhookEvent = new WebhookEvent(
                eventId,
                endToEndId,
                eventType,
                occurredAt
        );

        webhookEventRepository.save(webhookEvent);

        PixTransfer pixTransfer = pixTransferRepository.findByEndToEndId(webhookEvent.getEndToEndId())
                .orElseThrow(() -> new IllegalStateException("PixTransfer not found"));

        pixTransfer.setStatus(PixTransferStatus.CONFIRMED);

        pixTransferRepository.save(pixTransfer);

        log.info("Webhook processado com sucesso: eventId: {} , endToEndId: {} , status: CONFIRMED", eventId, endToEndId);
    }
}
