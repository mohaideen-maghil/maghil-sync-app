package com.example.sync.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.sync.dto.MhOrderDto;
import io.nats.client.JetStream;
import io.nats.client.api.PublishAck;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PublisherService {

    private final JetStream jetStream;
    private final ObjectMapper objectMapper;
    private final String subject;

    public PublisherService(JetStream jetStream,
                            ObjectMapper objectMapper,
                            @Value("${nats.subject}") String subject) {
        this.jetStream = jetStream;
        this.objectMapper = objectMapper;
        this.subject = subject;
    }

    public PublishAck publish(MhOrderDto dto) throws Exception {
        byte[] payload = objectMapper.writeValueAsBytes(dto);
        log.info("Publishing order {}", dto.getFullName());
        return jetStream.publish(subject, payload);
    }
}
