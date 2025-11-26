package com.financepix.pixservicerest.adapters.controller;

import com.financepix.pixservicerest.adapters.controller.dto.WebhookEventRequest;
import com.financepix.pixservicerest.application.usecase.ProcessWebhookUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pix")
public class WebhookController {

    private final ProcessWebhookUseCase processWebhookUseCase;

    public WebhookController(ProcessWebhookUseCase processWebhookUseCase){
        this.processWebhookUseCase = processWebhookUseCase;
    }

    @PostMapping("/webhook")
    public ResponseEntity<Void> receiveWebhook(
            @RequestBody WebhookEventRequest request) {

        processWebhookUseCase.process(
                request.eventId(),
                request.endToEndId(),
                request.eventType(),
                request.occurredAt()
        );

        return ResponseEntity.ok().build();
    }

}
