package com.example.sync.controller;

import com.example.sync.dto.MhOrderDto;
import com.example.sync.service.PublisherService;
import io.nats.client.api.PublishAck;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class PublishController {

    private static final Logger log = LoggerFactory.getLogger(PublishController.class);
    private final PublisherService publisherService;

    public PublishController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @PostMapping("publish")
    public ResponseEntity<?> publish(@RequestBody MhOrderDto dto) {
        try {
            PublishAck ack = publisherService.publish(dto);
            return ResponseEntity.ok().body(ack.getSeqno());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping("/publish/bulk")
    public ResponseEntity<?> publishBulk(@RequestBody List<MhOrderDto> dtoList) {
        List<String> successOrders = new ArrayList<>();

        log.info(dtoList.size() + " orders to be published");

        for (MhOrderDto dto : dtoList) {
            try {

                PublishAck publish = publisherService.publish(dto);
                System.out.println("subscriber ack: " + publish);
                successOrders.add(dto.getCustomerId());
            }
            catch (Exception e) {
                log.error("Failed to publish order: {} - Error: {}", dto, e.getMessage());
                Map<String, Object> response = new HashMap<>();
                response.put("message", "Publishing stopped due to an error. Success records returned.");
                response.put("successOrders", successOrders);

                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }
        }

        Map<String, Object> response = new HashMap<>();
        response.put("message", "All orders published successfully.");
        response.put("successOrders", successOrders);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}