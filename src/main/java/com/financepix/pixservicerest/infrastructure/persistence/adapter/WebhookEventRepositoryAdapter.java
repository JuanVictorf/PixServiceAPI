package com.financepix.pixservicerest.infrastructure.persistence.adapter;

import com.financepix.pixservicerest.domain.model.WebhookEvent;
import com.financepix.pixservicerest.domain.repository.WebhookEventRepository;
import com.financepix.pixservicerest.infrastructure.persistence.entity.WebhookEventEntity;
import com.financepix.pixservicerest.infrastructure.persistence.repository.SpringDataWebhookEventRepository;
import org.springframework.stereotype.Component;

@Component
public class WebhookEventRepositoryAdapter implements WebhookEventRepository {

    private final SpringDataWebhookEventRepository springDataWebhookEventRepository;

    public WebhookEventRepositoryAdapter(SpringDataWebhookEventRepository springDataWebhookEventRepository){
        this.springDataWebhookEventRepository = springDataWebhookEventRepository;
    }

    @Override
    public boolean exists(String eventId){
        return springDataWebhookEventRepository.existsById(eventId);
    }

    @Override
    public void save(WebhookEvent webhookEvent){
        WebhookEventEntity entity = new WebhookEventEntity(
                webhookEvent.getEventId(),
                webhookEvent.getEndToEndId(),
                webhookEvent.getEventType(),
                webhookEvent.getOccurredAt()
        );

        springDataWebhookEventRepository.save(entity);
    }

}
